package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.ExamQuestionBankAddReq;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.converter.ExamQuestionBankConverter;
import cn.com.pinai.center.repository.ExamQuestionBankRepository;
import cn.com.pinai.center.repository.ExaminationScopeRepository;
import cn.com.pinai.center.service.ExamQuestionBankService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.core.constant.FileUploadResponseCode;
import cn.com.pinai.core.constant.RightAndWrongEnum;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.exception.FileUploadException;
import cn.com.pinai.fm.bean.entity.ExcelErrorDataEntity;
import cn.com.pinai.fm.service.FmService;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.minio.helper.MinioUtil;
import cn.com.pinai.service.minio.prop.MinioProperties;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ExamQuestionBankServiceImpl implements ExamQuestionBankService {

    @Resource
    private ExamQuestionBankRepository repository;
    @Resource
    private ExaminationScopeRepository examinationScopeRepository;
    @Resource
    private ExamQuestionBankConverter converter;
    @Resource
    private MinioUtil minioUtil;
    @Resource
    private MinioProperties minioProperties;
    @Resource
    private IdGenerator idGenerator;
    @Resource
    private UserFeign userFeign;
    @Resource
    private FmService fmService;

    @Override
    public Integer add(MultipartFile[] files, ExamQuestionBankAddReq req) {
        if (YesOrNotEnum.YES.getStatus().equals(req.getIsPicture())) {
            // 图片题批量上传
            return this.batchAddImageQuestions(files, req);
        } else {
            // 检查上传的文件是否符合
            this.checkExcel(files, req);
            // 选择题、判断题批量上传
            return this.batchAddExcelQuestions(files, req);
        }
    }

    private void checkExcel(MultipartFile[] files, ExamQuestionBankAddReq req) {
        if (files == null || files.length == 0 || files[0].isEmpty()) {
            throw new BusinessException(BasicDataResponseCode.FILE_NOT_EXISTS);
        }

        MultipartFile file = files[0];
        boolean isChoiceQuestion = "2".equals(req.getQuestionType());
        ExcelErrorDataEntity errorDataEntity = new ExcelErrorDataEntity();

        try (InputStream inputStream = file.getInputStream()) {
            if (isChoiceQuestion) {
                // 处理选择题文件
                errorDataEntity = handleChoiceQuestions(inputStream, errorDataEntity);
            } else {
                // 处理判断题文件
                errorDataEntity = handleJudgeQuestions(inputStream, errorDataEntity);
            }

            if (!errorDataEntity.getErrorMessageList().isEmpty()) {
                createImportTaskWithErrors(file, errorDataEntity, isChoiceQuestion);
            }
        } catch (FileUploadException e) {
            log.error("文件结构验证错误: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("上传文件异常", e);
            throw new BusinessException(BasicDataResponseCode.FILE_INCORRECT);
        }
    }

    private ExcelErrorDataEntity handleChoiceQuestions(InputStream inputStream, ExcelErrorDataEntity errorDataEntity) {
        List<ExamChoiceQuestionDataEntity> dataList = EasyExcel.read(inputStream)
                .head(ExamChoiceQuestionDataEntity.class)
                .sheet()
                .doReadSync();
        if (!validateChoiceQuestionStructure(dataList)) {
            throw new FileUploadException(FileUploadResponseCode.FILE_STRUCTURE_CHOICE_ERROR);
        }
        errorDataEntity.setDataList(dataList);
        return validateChoiceDataList(dataList, errorDataEntity);
    }

    private boolean validateChoiceQuestionStructure(List<ExamChoiceQuestionDataEntity> dataList) {
        if (dataList.isEmpty()) {
            return false;
        }

        ExamChoiceQuestionDataEntity sampleData = dataList.get(0);
        return sampleData.getIsMultiple() != null;
    }


    private ExcelErrorDataEntity handleJudgeQuestions(InputStream inputStream, ExcelErrorDataEntity errorDataEntity) {
        List<ExamJudgeQuestionDataEntity> dataList = EasyExcel.read(inputStream)
                .head(ExamJudgeQuestionDataEntity.class)
                .sheet()
                .doReadSync();
        if (!validateJudgeQuestionStructure(dataList)) {
            throw new FileUploadException(FileUploadResponseCode.FILE_STRUCTURE_JUDGE_ERROR);
        }
        errorDataEntity.setDataList(dataList);
        return validateJudgeDataList(dataList, errorDataEntity);
    }

    private boolean validateJudgeQuestionStructure(List<ExamJudgeQuestionDataEntity> dataList) {
        if (dataList.isEmpty()) {
            return false;
        }

        ExamJudgeQuestionDataEntity sampleData = dataList.get(0);
        return sampleData.getQuestionResult().contains(RightAndWrongEnum.RIGHT.getDesc()) || sampleData.getQuestionResult().contains(RightAndWrongEnum.WRONG.getDesc());
    }

    private ExcelErrorDataEntity validateChoiceDataList(List<ExamChoiceQuestionDataEntity> dataList, ExcelErrorDataEntity errorDataEntity) {
        List<String> errorMessageList = new ArrayList<>();
        List<ExamChoiceQuestionDataEntity> failData = new ArrayList<>();
        for (ExamChoiceQuestionDataEntity data : dataList) {
            String errorMessage = validateChoiceData(data);
            if (StrUtil.isNotBlank(errorMessage)) {
                errorMessageList.add(errorMessage);
                failData.add(data);
            }
        }
        errorDataEntity.setErrorMessageList(errorMessageList);
        errorDataEntity.setFailData(failData);
        return errorDataEntity;
    }

    private ExcelErrorDataEntity validateJudgeDataList(List<ExamJudgeQuestionDataEntity> dataList, ExcelErrorDataEntity errorDataEntity) {
        List<String> errorMessageList = new ArrayList<>();
        List<ExamJudgeQuestionDataEntity> failData = new ArrayList<>();
        for (ExamJudgeQuestionDataEntity data : dataList) {
            String errorMessage = validateJudgeData(data);
            if (StrUtil.isNotBlank(errorMessage)) {
                errorMessageList.add(errorMessage);
                failData.add(data);
            }
        }
        errorDataEntity.setErrorMessageList(errorMessageList);
        errorDataEntity.setFailData(failData);
        return errorDataEntity;
    }

    private void createImportTaskWithErrors(MultipartFile file, ExcelErrorDataEntity errorDataEntity, boolean isChoiceQuestion) {
        Class<?> entityClass = isChoiceQuestion ? ExamChoiceQuestionDataEntity.class : ExamJudgeQuestionDataEntity.class;
        fmService.createImportTask(entityClass, file, errorDataEntity);
        throw new FileUploadException(FileUploadResponseCode.FILE_INCORRECT);
    }

    private String validateJudgeData(ExamJudgeQuestionDataEntity data) {
        if (StrUtil.isBlank(data.getQuestionContent())) {
            return "试题内容不能为空";
        }
        if (StrUtil.isBlank(data.getQuestionResult()) || (!RightAndWrongEnum.RIGHT.getDesc().equals(data.getQuestionResult()) && !RightAndWrongEnum.WRONG.getDesc().equals(data.getQuestionResult()))) {
            return "答案只能是对或者错";
        }
        return null;
    }

    private String validateChoiceData(ExamChoiceQuestionDataEntity data) {
        if (StrUtil.isBlank(data.getQuestionContent().trim())) {
            return "试题内容不能为空";
        }
        if (StrUtil.isBlank(data.getQuestionOption()) || !data.getQuestionOption().contains("||")) {
            return "选项格式错误，必须包含||";
        }
        if (StrUtil.isBlank(data.getIsMultiple().trim())) {
            return "是否多选不能为空";
        }
        if (StrUtil.isBlank(data.getQuestionResult().trim())) {
            return "试题答案不能为空";
        }
        if (!"是".equals(data.getIsMultiple()) && !"否".equals(data.getIsMultiple())) {
            return "是否多选只能是或者否";
        }
        if ("是".equals(data.getIsMultiple()) && !data.getQuestionResult().contains("&")) {
            return "多选题答案必须包含&";
        }
        if ("是".equals(data.getIsMultiple())) {
            String[] results = data.getQuestionResult().trim().split("&");
            // 如果data.getQuestionResult()最后一个字符是&，则说明最后一个选项没有填，报错
            if (data.getQuestionResult().trim().startsWith("&") || data.getQuestionResult().trim().endsWith("&")) {
                return "多选题答案填写错误";
            }
            // data.getQuestionContent()不包含results中任何一个直接报错
            for (String result : results) {
                if (!data.getQuestionOption().contains(result)) {
                    return "多选题答案填写错误";
                }
            }
        }
        if ("否".equals(data.getIsMultiple()) && data.getQuestionResult().contains("&")) {
            return "单选题答案不能包含&";
        }
        if ("否".equals(data.getIsMultiple()) && !data.getQuestionOption().contains(data.getQuestionResult())) {
            return "单选题答案填写错误";
        }
        return null;
    }


    /**
     * 选择题、判断题批量上传
     *
     * @param req
     */
    private Integer batchAddExcelQuestions(MultipartFile[] files, ExamQuestionBankAddReq req) {
        List<ExamQuestionBankEntity> entities = new ArrayList<>();
        MultipartFile file = files[0];
        try {
            InputStream inputStream = file.getInputStream();
            // 调用EasyExcel的read方法进行读取，同步方式，一次读取完毕
            List<ExamChoiceQuestionDataEntity> dataList = EasyExcel.read(inputStream).head(ExamChoiceQuestionDataEntity.class).sheet().doReadSync();
            for (ExamChoiceQuestionDataEntity examChoiceQuestionDataEntity : dataList) {
                ExamQuestionBankEntity entity = converter.questionImportToEntity(examChoiceQuestionDataEntity);
                entity.setQuestionId(idGenerator.getQuestionId());
                entity.setQuestionType(req.getQuestionType());
                entity.setMachineTypeName(req.getMachineTypeName());
                entity.setScopeId(req.getScopeId());
                entity.setQuestionContent(examChoiceQuestionDataEntity.getQuestionContent());
                entity.setQuestionResult(examChoiceQuestionDataEntity.getQuestionResult());
                if (StrUtil.isNotBlank(examChoiceQuestionDataEntity.getQuestionOption())) {
                    entity.setQuestionOption(examChoiceQuestionDataEntity.getQuestionOption());
                }
                if (StrUtil.isNotBlank(examChoiceQuestionDataEntity.getIsMultiple())) {
                    entity.setIsMultiple(examChoiceQuestionDataEntity.getIsMultiple().equals(RightAndWrongEnum.RIGHT.getStatus()) ? RightAndWrongEnum.RIGHT.getStatus() : RightAndWrongEnum.WRONG.getStatus());
                }
                entities.add(entity);
            }
            repository.batchAdd(entities);
        } catch (Exception e) {
            log.error("上传文件异常", e);
            throw new BusinessException(CommonResponseCode.UPLOAD_FAILURE);
        }
        return entities.size();
    }

    /**
     * 图片题批量上传
     *
     * @param req
     */
    private Integer batchAddImageQuestions(MultipartFile[] files, ExamQuestionBankAddReq req) {
        List<ExamQuestionBankEntity> entities = new ArrayList<>();
        try {
            for (MultipartFile multipartFile : files) {
                ExamQuestionBankEntity entity = new ExamQuestionBankEntity();
                String fileName = multipartFile.getOriginalFilename();
                String endpoint = minioProperties.getEndpoint();
                String bucket = minioProperties.getBucket();
                String fileAddress = endpoint + StrUtil.SLASH + bucket + StrUtil.SLASH + fileName;
                minioUtil.uploadFile(fileName, multipartFile);

                entity.setQuestionId(idGenerator.getQuestionId());
                entity.setQuestionId(idGenerator.getQuestionId());
                entity.setQuestionType(req.getQuestionType());
                entity.setMachineTypeName(req.getMachineTypeName());
                entity.setScopeId(req.getScopeId());
                entity.setQuestionContent(fileAddress);
                entity.setQuestionResult(req.getPictureResult());
                entities.add(entity);
            }
        } catch (Exception e) {
            log.error("上传文件异常", e);
            throw new BusinessException(CommonResponseCode.UPLOAD_FAILURE);
        }
        repository.batchAdd(entities);
        return entities.size();
    }

    @Override
    public boolean delete(String id) {
        return repository.delete(id);
    }

    @Override
    public PageResult<ExamQuestionBankEntity> pageQuery(ExamQuestionBankQueryEntity queryEntity, PageQueryEntity
            pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<ExamQuestionBankEntity> pageResult = repository.pageQuery(queryEntity, pageQuery);
        pageResult.getData().forEach(item -> {
            ExaminationScopeEntity scopeEntity = examinationScopeRepository.getScopeByScopeId(item.getScopeId());
            if (ObjectUtil.isNotNull(scopeEntity)) {
                item.setScopeName(scopeEntity.getScopeName());
            }
        });
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public int countByType(String questionType, String machineTypeName, String scopeId) {
        return repository.countByType(questionType, machineTypeName, scopeId);
    }
}
