package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsQueryEntity;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.repository.GaugeMaintenanceItemsRepository;
import cn.com.pinai.center.service.GaugeMaintenanceItemsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Service
public class GaugeMaintenanceItemsServiceImpl implements GaugeMaintenanceItemsService {

    @Resource
    private GaugeMaintenanceItemsRepository gaugeMaintenanceItemsRepository;

    @Resource
    private UserFeign userFeign;

    @Override
    public boolean delete(int id) {
        return gaugeMaintenanceItemsRepository.del(id);
    }

    @Override
    public boolean add(GaugeMaintenanceItemsEntity gaugeMaintenanceItemsEntity) {
        GaugeMaintenanceItemsEntity entity = gaugeMaintenanceItemsRepository.getEntityByContent(gaugeMaintenanceItemsEntity.getContent());
        Assert.isNull(entity, GaugeResponseCode.GAUGE_CONTENT_EXISTED, gaugeMaintenanceItemsEntity.getContent());
        return gaugeMaintenanceItemsRepository.add(gaugeMaintenanceItemsEntity);
    }

    @Override
    public boolean edit(GaugeMaintenanceItemsEntity gaugeMaintenanceItemsEntity) {
        return gaugeMaintenanceItemsRepository.edit(gaugeMaintenanceItemsEntity);
    }


    @Override
    public PageResult<GaugeMaintenanceItemsEntity> pageQuery(GaugeMaintenanceItemsQueryEntity gaugeMaintenanceItemsQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(gaugeMaintenanceItemsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), gaugeMaintenanceItemsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                gaugeMaintenanceItemsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<GaugeMaintenanceItemsEntity> pageResult = gaugeMaintenanceItemsRepository.pageQuery(gaugeMaintenanceItemsQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<GaugeMaintenanceItemsEntity> listQuery(GaugeMaintenanceItemsQueryEntity gaugeMaintenanceItemsQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(gaugeMaintenanceItemsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), gaugeMaintenanceItemsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                gaugeMaintenanceItemsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<GaugeMaintenanceItemsEntity> data = gaugeMaintenanceItemsRepository.list(gaugeMaintenanceItemsQueryEntity);
        InjectRelation.inject(data);
        return data;
    }

    @Override
    public List<GaugeMaintenanceItemsEntity> listAll() {
        return gaugeMaintenanceItemsRepository.listAll();
    }
}