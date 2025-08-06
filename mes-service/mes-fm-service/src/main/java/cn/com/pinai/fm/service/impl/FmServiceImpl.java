package cn.com.pinai.fm.service.impl;

import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.FileHelper;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.core.helper.UuidHelper;
import cn.com.pinai.fm.bean.api.req.FmExportTaskCreateReq;
import cn.com.pinai.fm.bean.entity.ExcelErrorDataEntity;
import cn.com.pinai.fm.bean.entity.FmImportExportEntity;
import cn.com.pinai.fm.bean.entity.FmImportExportQueryEntity;
import cn.com.pinai.fm.constant.FmTaskStatusEnum;
import cn.com.pinai.fm.constant.FmTaskTypeEnum;
import cn.com.pinai.fm.exec.ExportExec;
import cn.com.pinai.fm.exec.ImportExec;
import cn.com.pinai.fm.repository.FmImportExportRepository;
import cn.com.pinai.fm.service.FmService;
import cn.com.pinai.service.minio.helper.MinioUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.handler.RowWriteHandler;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.metadata.holder.WriteTableHolder;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Date;

@Service
@Slf4j
public class FmServiceImpl implements FmService {

    @Resource
    private MinioUtil minioUtil;
    @Resource
    private FmImportExportRepository fmImportExportRepository;
    @Resource
    private ImportExec importExec;
    @Resource
    private ExportExec exportExec;

    @Override
    public FmImportExportEntity createImportTask(MultipartFile file, String identifier, String param) {
        // 获取文件后缀
        String suffix = FileHelper.getSuffix(file);
        // 新生成的文件名
        String fileName = UuidHelper.getSimpleUuid() + StrUtil.DOT + suffix;
        try {
            minioUtil.uploadFile(fileName, file);
        } catch (Exception e) {
            log.error("上传文件异常", e);
            throw new BusinessException(CommonResponseCode.UPLOAD_FAILURE);
        }
        // 创建任务
        FmImportExportEntity fmImportExportEntity = new FmImportExportEntity();
        fmImportExportEntity.setTaskType(FmTaskTypeEnum.IMPORT.getType());
        fmImportExportEntity.setIdentifier(identifier);
        fmImportExportEntity.setOriginalFileName(file.getOriginalFilename());
        fmImportExportEntity.setSaveFileName(fileName);
        fmImportExportEntity.setParam(param);
        fmImportExportEntity.setCreateUser(TokenHelper.getUserId());
        // 保存
        fmImportExportRepository.save(fmImportExportEntity);
        // 先使用最简单的方式
        importExec.execImportTask(fmImportExportEntity);
        return fmImportExportEntity;
    }

    @Override
    public FmImportExportEntity createExportTask(FmExportTaskCreateReq fmExportTaskCreateReq) {
        FmImportExportEntity fmImportExportEntity = new FmImportExportEntity();
        fmImportExportEntity.setTaskType(FmTaskTypeEnum.EXPORT.getType());
        fmImportExportEntity.setOriginalFileName(fmExportTaskCreateReq.getFileName());
        fmImportExportEntity.setIdentifier(fmExportTaskCreateReq.getIdentifier());
        fmImportExportEntity.setParam(fmExportTaskCreateReq.getParam());
        fmImportExportEntity.setCreateUser(TokenHelper.getUserId());
        fmImportExportEntity.setCreateTime(new Date());
        fmImportExportRepository.save(fmImportExportEntity);
        exportExec.execExportTask(fmImportExportEntity);
        return fmImportExportEntity;
    }

    @Override
    public PageResult<FmImportExportEntity> pageQuery(FmImportExportQueryEntity fmImportExportQueryEntity, PageQueryEntity pageQueryEntity) {
        return fmImportExportRepository.pageQuery(fmImportExportQueryEntity, pageQueryEntity);
    }

    @Override
    public void downloadTemplate(String identifier) throws IOException {
        importExec.downloadTemplate(identifier);
    }

    @Override
    public FmImportExportEntity createExportFeign(String fileAddress, int total, Date start, Date end) {
        FmImportExportEntity fmImportExportEntity = new FmImportExportEntity();
        fmImportExportEntity.setTaskType(FmTaskTypeEnum.EXPORT.getType());
        fmImportExportEntity.setOriginalFileName(fileAddress);
        fmImportExportEntity.setSaveFileName(fileAddress);
        fmImportExportEntity.setIdentifier("createExportFeign");
        fmImportExportEntity.setParam("");
        fmImportExportEntity.setCreateUser(TokenHelper.getUserId());
        fmImportExportEntity.setCreateTime(new Date());
        fmImportExportEntity.setTotal(total);
        fmImportExportEntity.setStatus(FmTaskStatusEnum.COMPLETE.getStatus());
        fmImportExportEntity.setIsSuccess(1);
        fmImportExportEntity.setSuccessCount(total);
        fmImportExportEntity.setFmTaskId(UuidHelper.getSimpleUuid());
        if (start != null) {
            fmImportExportEntity.setExecutionTime(start);
        }
        if (end != null) {
            fmImportExportEntity.setCompleteTime(end);
        }
        fmImportExportRepository.save(fmImportExportEntity);
        return fmImportExportEntity;
    }

    @Override
    public void createImportTask(Class<?> dataClass, MultipartFile file, ExcelErrorDataEntity errorDataEntity) {
        Date start = new Date();
        ByteArrayInputStream failFileInputStream = null;
        String failFileName = null;
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            EasyExcel.write(outputStream, dataClass).sheet().registerWriteHandler(new RowWriteHandler() {
                @Override
                public void afterRowDispose(WriteSheetHolder writeSheetHolder, WriteTableHolder writeTableHolder, Row row, Integer relativeRowIndex, Boolean isHead) {
                    short lastCellNum = row.getLastCellNum();
                    CellStyle cellStyle = row.getCell(lastCellNum - 1).getCellStyle();
                    row.createCell(lastCellNum);
                    Cell cell = row.getCell(lastCellNum);
                    cell.setCellStyle(cellStyle);
                    if (isHead) {
                        cell.setCellValue("失败原因");
                    } else {
                        cell.setCellValue(errorDataEntity.getErrorMessageList().get(row.getRowNum() - 1));
                    }
                }
            }).doWrite(errorDataEntity.getFailData());
            failFileInputStream = new ByteArrayInputStream(outputStream.toByteArray());
            failFileName = UuidHelper.getSimpleUuid() + StrUtil.DOT + FileHelper.getSuffix(file.getOriginalFilename());
            minioUtil.uploadFile(failFileName, failFileInputStream);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        if (StrUtil.isNotBlank(failFileName)) {
            FmImportExportEntity fmImportExportEntity = new FmImportExportEntity();
            fmImportExportEntity.setTaskType(FmTaskTypeEnum.IMPORT.getType());
            fmImportExportEntity.setOriginalFileName(file.getOriginalFilename());
            fmImportExportEntity.setSaveFileName(failFileName);
            fmImportExportEntity.setFailFileName(failFileName);
            fmImportExportEntity.setIdentifier("createImportTask");
            fmImportExportEntity.setParam("");
            fmImportExportEntity.setCreateUser(TokenHelper.getUserId());
            fmImportExportEntity.setCreateTime(new Date());
            fmImportExportEntity.setTotal(errorDataEntity.getDataList().size());
            fmImportExportEntity.setStatus(FmTaskStatusEnum.COMPLETE.getStatus());
            fmImportExportEntity.setIsSuccess(0);
            fmImportExportEntity.setSuccessCount(errorDataEntity.getDataList().size() - errorDataEntity.getFailData().size());
            fmImportExportEntity.setFailCount(errorDataEntity.getFailData().size());
            fmImportExportEntity.setFmTaskId(UuidHelper.getSimpleUuid());
            fmImportExportEntity.setExecutionTime(start);
            fmImportExportEntity.setCompleteTime(new Date());
            fmImportExportRepository.save(fmImportExportEntity);
        }
    }

    @Override
    public FmImportExportEntity createCopyFeign(String fileAddress, int total, Date start, String fmTaskId) {
        FmImportExportEntity fmImportExportEntity = new FmImportExportEntity();
        fmImportExportEntity.setTaskType(FmTaskTypeEnum.EXPORT.getType());
        fmImportExportEntity.setOriginalFileName(fileAddress);
        fmImportExportEntity.setSaveFileName(fileAddress);
        fmImportExportEntity.setIdentifier("createExportFeign");
        fmImportExportEntity.setParam("");
        fmImportExportEntity.setCreateUser(TokenHelper.getUserId());
        fmImportExportEntity.setCreateTime(new Date());
        fmImportExportEntity.setTotal(total);
        fmImportExportEntity.setStatus(FmTaskStatusEnum.EXECUTING.getStatus());
        fmImportExportEntity.setIsSuccess(1);
        fmImportExportEntity.setFmTaskId(fmTaskId);
        if (start != null) {
            fmImportExportEntity.setExecutionTime(start);
        }
        fmImportExportRepository.save(fmImportExportEntity);
        return fmImportExportEntity;
    }

    @Override
    public boolean updateFmFeign(String fmTaskId, String status, int total, int error) {

        return fmImportExportRepository.updateByFmTaskId(fmTaskId, status,total,error);
    }
}
