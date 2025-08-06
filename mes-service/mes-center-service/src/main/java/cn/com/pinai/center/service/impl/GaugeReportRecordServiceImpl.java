package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeReportRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeReportRecordQueryEntity;
import cn.com.pinai.center.repository.GaugeReportRecordRepository;
import cn.com.pinai.center.service.GaugeReportRecordService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.GaugeCategoryEnum;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 治具报工记录服务实现类
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Service
@Slf4j
public class GaugeReportRecordServiceImpl implements GaugeReportRecordService{

    @Resource
    private GaugeReportRecordRepository gaugeReportRecordRepository;

    @Resource
    private UserFeign userFeign;

    @Override
    public boolean delete(String id) {
        return gaugeReportRecordRepository.del(id);
    }

    @Override
    public boolean add(GaugeReportRecordEntity gaugeReportRecordEntity) {
        return gaugeReportRecordRepository.add(gaugeReportRecordEntity);
    }

    @Override
    public PageResult<GaugeReportRecordEntity> pageQuery(GaugeReportRecordQueryEntity gaugeReportRecordQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(gaugeReportRecordQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), gaugeReportRecordQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                gaugeReportRecordQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<GaugeReportRecordEntity> pageResult = gaugeReportRecordRepository.pageQuery(gaugeReportRecordQueryEntity, pageQueryEntity);
        List<GaugeReportRecordEntity> data = pageResult.getData();
        for (GaugeReportRecordEntity entity : data) {
            String categoryDesc = GaugeCategoryEnum.getDescByType(entity.getCategory());
            entity.setCategoryDesc(categoryDesc);
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<GaugeReportRecordEntity> listQuery(GaugeReportRecordQueryEntity gaugeReportRecordQueryEntity) {
        if (StrUtil.isNotBlank(gaugeReportRecordQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), gaugeReportRecordQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                gaugeReportRecordQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<GaugeReportRecordEntity> data = gaugeReportRecordRepository.list(gaugeReportRecordQueryEntity);
        for (GaugeReportRecordEntity entity : data) {
            String categoryDesc = GaugeCategoryEnum.getDescByType(entity.getCategory());
            entity.setCategoryDesc(categoryDesc);
        }
        InjectRelation.inject(data);
        return data;
    }

}