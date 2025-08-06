package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.entity.FirstSampleCheckDataEntity;
import cn.com.pinai.center.bean.dataobject.FirstSampleReportDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.converter.FirstSampleReportConverter;
import cn.com.pinai.center.repository.FirstSampleReportRepository;
import cn.com.pinai.center.repository.InspectItemRepository;
import cn.com.pinai.center.repository.InspectNormsRepository;
import cn.com.pinai.center.repository.WorkProcedureRepository;
import cn.com.pinai.center.service.FirstSampleReportService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.GaugeTypeEnum;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.constant.UpkeepEnum;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
* <p>
* 首样报告 服务实现类
* </p>
*
* @author pinai
* @since 2024-05-29 15:13:19
*/
@Service
public class FirstSampleReportServiceImpl implements FirstSampleReportService {

    @Resource
    private FirstSampleReportRepository firstSampleReportRepository;

    @Resource
    private FirstSampleReportConverter firstSampleReportConverter;

    @Resource
    private UserFeign userFeign;

    @Resource
    private WorkProcedureRepository workProcedureRepository;

    @Resource
    private InspectItemRepository inspectItemRepository;

    @Resource
    private InspectNormsRepository inspectNormsRepository;


    @Override
    public void add(FirstSampleReportEntity firstSampleReportEntity) {
        // TODO:校验重复、生成序列号
        List<FirstSampleCheckDataEntity> checkDataEntities = firstSampleReportEntity.getCheckDataEntities();
        Assert.isFalse((checkDataEntities.size() <= 0), BasicDataResponseCode.CHECK_DATA_IS_NULL);
        WorkProcedureEntity workProcedureEntity = workProcedureRepository.getByCode(firstSampleReportEntity.getWorkProcedureCode());
        firstSampleReportEntity.setWorkProcedureName(workProcedureEntity.getName());



        List<FirstSampleReportDO> dos = new ArrayList<>();
        for (FirstSampleCheckDataEntity dataEntity:checkDataEntities
             ) {
            InspectItemEntity inspectItemEntity = inspectItemRepository.getByCode(dataEntity.getInspectCode());
            dataEntity.setInspectName(inspectItemEntity.getInspectName());

            InspectNormsEntity inspectNormsEntity = inspectNormsRepository.getById(dataEntity.getInspectNormsId());
            dataEntity.setMethod(inspectNormsEntity.getMethod());
            dataEntity.setNorms(inspectNormsEntity.getNorms());

            FirstSampleReportDO firstSampleReportDO = firstSampleReportConverter.checkDataToDo(dataEntity,firstSampleReportEntity);
            dos.add(firstSampleReportDO);
        }
        firstSampleReportRepository.add(dos);
    }

    @Override
    public void edit(FirstSampleReportEntity firstSampleReportEntity) {
        firstSampleReportRepository.edit(firstSampleReportEntity);
    }

    @Override
    public PageResult<FirstSampleReportEntity> pageQuery(FirstSampleReportQueryEntity firstSampleReportQueryEntity, PageQueryEntity
    pageQueryEntity) {
        if (StrUtil.isNotBlank(firstSampleReportQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), firstSampleReportQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                firstSampleReportQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }

        if(firstSampleReportQueryEntity.getCreateTime() != null){
            List<Date> specifyDateInterval = DateHelper.getSpecifyDateInterval(firstSampleReportQueryEntity.getCreateTime());
            firstSampleReportQueryEntity.setCreateTimeInterval(specifyDateInterval);
            firstSampleReportQueryEntity.setCreateTime(null);
        }


        PageResult<FirstSampleReportEntity> pageResult = firstSampleReportRepository.pageQuery(firstSampleReportQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<FirstSampleReportEntity> queryList(FirstSampleReportQueryEntity firstSampleReportQueryEntity) {
        if (StrUtil.isNotBlank(firstSampleReportQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), firstSampleReportQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                firstSampleReportQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        if(firstSampleReportQueryEntity.getCreateTime() != null){
            List<Date> specifyDateInterval = DateHelper.getSpecifyDateInterval(firstSampleReportQueryEntity.getCreateTime());
            firstSampleReportQueryEntity.setCreateTimeInterval(specifyDateInterval);
            firstSampleReportQueryEntity.setCreateTime(null);
        }
        List<FirstSampleReportEntity> data = firstSampleReportRepository.list(firstSampleReportQueryEntity);
        InjectRelation.inject(data);
        List<FirstSampleCheckDataEntity> CheckDataEntities = new ArrayList<>();
        for (FirstSampleReportEntity entity: data
             ) {
            FirstSampleCheckDataEntity checkDataEntity = firstSampleReportConverter.reportEntityToCheckDataEntity(entity);
            CheckDataEntities.add(checkDataEntity);
        }
        if(data.size() > 0){
            data.get(0).setCheckDataEntities(CheckDataEntities);
        }
        return data;
    }
}