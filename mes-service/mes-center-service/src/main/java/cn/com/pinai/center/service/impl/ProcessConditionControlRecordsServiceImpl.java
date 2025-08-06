package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.entity.ProcessConditionControlCheckDataEntity;
import cn.com.pinai.center.bean.api.entity.ProcessConditionControlExcelExportDataEntity;
import cn.com.pinai.center.bean.dataobject.ProcessConditionControlRecordsDO;
import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsQueryEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.converter.ProcessConditionControlRecordsConverter;
import cn.com.pinai.center.repository.ProcessConditionControlRecordsRepository;
import cn.com.pinai.center.repository.WorkProcedureRepository;
import cn.com.pinai.center.service.ProcessConditionControlRecordsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
* <p>
* 制程条件管制 服务实现类
* </p>
*
* @author pinai
* @since 2024-06-12 10:59:07
*/
@Service
public class ProcessConditionControlRecordsServiceImpl implements ProcessConditionControlRecordsService {

    @Resource
    private ProcessConditionControlRecordsRepository processConditionControlRecordsRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private WorkProcedureRepository workProcedureRepository;

    @Resource
    private ProcessConditionControlRecordsConverter processConditionControlRecordsConverter;

    @Override
    public void add(ProcessConditionControlRecordsEntity processConditionControlRecordsEntity) {
        // TODO:校验重复、生成序列号
        List<ProcessConditionControlCheckDataEntity> checkDataEntities = processConditionControlRecordsEntity.getCheckDataEntities();
        Assert.isFalse((checkDataEntities.size() <= 0), BasicDataResponseCode.CHECK_DATA_IS_NULL);
        WorkProcedureEntity workProcedureEntity = workProcedureRepository.getByCode(processConditionControlRecordsEntity.getWorkProcedureCode());
        processConditionControlRecordsEntity.setWorkProcedureName(workProcedureEntity.getName());

        List<ProcessConditionControlRecordsDO> dos = new ArrayList<>();
        Date date = new Date();
        for (ProcessConditionControlCheckDataEntity dataEntity:checkDataEntities
        ) {
            ProcessConditionControlRecordsDO firstSampleReportDO = processConditionControlRecordsConverter.checkDataToDo(dataEntity,processConditionControlRecordsEntity);
            firstSampleReportDO.setCheckTime(date);
            dos.add(firstSampleReportDO);
        }

        processConditionControlRecordsRepository.add(dos);
    }

    @Override
    public void edit(ProcessConditionControlRecordsEntity processConditionControlRecordsEntity) {
        processConditionControlRecordsRepository.edit(processConditionControlRecordsEntity);
    }

    @Override
    public PageResult<ProcessConditionControlRecordsEntity> pageQuery(ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity, PageQueryEntity
    pageQueryEntity) {
        if (StrUtil.isNotBlank(processConditionControlRecordsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), processConditionControlRecordsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                processConditionControlRecordsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }

        if(processConditionControlRecordsQueryEntity.getCheckTime() != null){
            List<Date> specifyDateInterval = DateHelper.getSpecifyDateInterval(processConditionControlRecordsQueryEntity.getCheckTime());
            processConditionControlRecordsQueryEntity.setCreateTimeInterval(specifyDateInterval);
            processConditionControlRecordsQueryEntity.setCheckTime(null);
        }


        PageResult<ProcessConditionControlRecordsEntity> pageResult = processConditionControlRecordsRepository.pageQuery(processConditionControlRecordsQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<ProcessConditionControlRecordsEntity> queryList(ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity) {
        if (StrUtil.isNotBlank(processConditionControlRecordsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), processConditionControlRecordsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                processConditionControlRecordsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }

        if(processConditionControlRecordsQueryEntity.getCheckTime() != null){
            List<Date> specifyDateInterval = DateHelper.getSpecifyDateInterval(processConditionControlRecordsQueryEntity.getCheckTime());
            List<Date> createTimeInterval = processConditionControlRecordsQueryEntity.getCreateTimeInterval();

            List<Date> finalTimeInterval = new ArrayList<>();

            if(specifyDateInterval.get(0).compareTo(createTimeInterval.get(0)) > 0){
                finalTimeInterval.add(specifyDateInterval.get(0));
            }else{
                finalTimeInterval.add(createTimeInterval.get(0));
            }

            if(specifyDateInterval.get(1).compareTo(createTimeInterval.get(1)) > 0){
                finalTimeInterval.add(createTimeInterval.get(1));
            }else{
                finalTimeInterval.add(specifyDateInterval.get(1));
            }

            processConditionControlRecordsQueryEntity.setCreateTimeInterval(finalTimeInterval);
            processConditionControlRecordsQueryEntity.setCheckTime(null);
        }

        ProcessConditionControlRecordsEntity resultEntity = new ProcessConditionControlRecordsEntity();

        List<ProcessConditionControlRecordsEntity> checkTimeData = processConditionControlRecordsRepository.groupByCheckTime(processConditionControlRecordsQueryEntity);
        for (int i = 0; i < checkTimeData.size(); i++) {
            resultEntity.setCheckTime(i,checkTimeData.get(i).getCheckTime());

            processConditionControlRecordsQueryEntity.setCreateTimeInterval(null);
            processConditionControlRecordsQueryEntity.setCheckTime(checkTimeData.get(i).getCheckTime());
            List<ProcessConditionControlRecordsEntity> data = processConditionControlRecordsRepository.list(processConditionControlRecordsQueryEntity);

            if(i == 0){
                List<ProcessConditionControlExcelExportDataEntity> excelExportDataEntities = new ArrayList<>();
                for (int j = 0; j < data.size(); j++) {
                    ProcessConditionControlExcelExportDataEntity excelExportDataEntity = new ProcessConditionControlExcelExportDataEntity();
                    ProcessConditionControlRecordsEntity recordsEntity =data.get(j);

                    if(i == 0 && j == 0){
                        resultEntity.setMaterialCode(recordsEntity.getMaterialCode());
                        resultEntity.setOrderId(recordsEntity.getOrderId());
                        resultEntity.setWorkProcedureCode(recordsEntity.getWorkProcedureCode());
                        resultEntity.setWorkProcedureName(recordsEntity.getWorkProcedureName());
                        resultEntity.setStationType(recordsEntity.getStationType());
                        resultEntity.setVerifier(recordsEntity.getVerifier());
                        resultEntity.setSpecificationValue(recordsEntity.getSpecificationValue());
                        resultEntity.setTolerance(recordsEntity.getTolerance());
                        resultEntity.setTestData1(recordsEntity.getTestData1());
                        resultEntity.setTestData2(recordsEntity.getTestData2());
                        resultEntity.setDescription(recordsEntity.getDescription());
                        resultEntity.setResult(recordsEntity.getResult());
                        resultEntity.setFinalResult(recordsEntity.getFinalResult());
                        resultEntity.setCheckTime(recordsEntity.getCheckTime());
                    }

                    excelExportDataEntity.setSpecificationValue(recordsEntity.getSpecificationValue().toString() + "±" + recordsEntity.getTolerance().toString());
                    excelExportDataEntity.setDescription(recordsEntity.getDescription());

                    excelExportDataEntity.setTestData(i,recordsEntity.getTestData1(),recordsEntity.getTestData2());
                    excelExportDataEntities.add(excelExportDataEntity);
                }
                resultEntity.setExportDataEntities(excelExportDataEntities);
            }else{
                List<ProcessConditionControlExcelExportDataEntity> excelExportDataEntities = resultEntity.getExportDataEntities();
                for (int j = 0; j < data.size(); j++) {
                    ProcessConditionControlExcelExportDataEntity excelExportDataEntity = excelExportDataEntities.get(j);
                    ProcessConditionControlRecordsEntity recordsEntity =data.get(j);
                    excelExportDataEntity.setTestData(i,recordsEntity.getTestData1(),recordsEntity.getTestData2());
                }
            }

        }


        List<ProcessConditionControlRecordsEntity> data = new ArrayList<>();
        data.add(resultEntity);
        return data;
    }
}