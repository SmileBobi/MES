package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsQueryEntity;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.repository.GaugeSpotCheckItemsRepository;
import cn.com.pinai.center.repository.GaugeSpotCheckItemsRepository;
import cn.com.pinai.center.service.GaugeSpotCheckItemsService;
import cn.com.pinai.center.service.GaugeSpotCheckItemsService;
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
 * @author junhe
 * @since 2024-03-04 11:35:07
 */
@Service
public class GaugeSpotCheckItemsServiceImpl implements GaugeSpotCheckItemsService {

    @Resource
    private GaugeSpotCheckItemsRepository gaugeSpotCheckItemsRepository;

    @Resource
    private UserFeign userFeign;

    @Override
    public boolean delete(int id) {
        return gaugeSpotCheckItemsRepository.del(id);
    }

    @Override
    public boolean add(GaugeSpotCheckItemsEntity gaugeSpotCheckItemsEntity) {
        GaugeSpotCheckItemsEntity entity = gaugeSpotCheckItemsRepository.getEntityByContentAndType(gaugeSpotCheckItemsEntity.getSpotCheckType(),gaugeSpotCheckItemsEntity.getContent());
        Assert.isNull(entity, GaugeResponseCode.GAUGE_SPOT_CHECK_CONTENT_EXISTED, gaugeSpotCheckItemsEntity.getContent());
        return gaugeSpotCheckItemsRepository.add(gaugeSpotCheckItemsEntity);
    }

    @Override
    public PageResult<GaugeSpotCheckItemsEntity> pageQuery(GaugeSpotCheckItemsQueryEntity gaugeSpotCheckItemsQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(gaugeSpotCheckItemsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), gaugeSpotCheckItemsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                gaugeSpotCheckItemsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<GaugeSpotCheckItemsEntity> pageResult = gaugeSpotCheckItemsRepository.pageQuery(gaugeSpotCheckItemsQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<GaugeSpotCheckItemsEntity> listQuery(GaugeSpotCheckItemsQueryEntity gaugeSpotCheckItemsQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(gaugeSpotCheckItemsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), gaugeSpotCheckItemsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                gaugeSpotCheckItemsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<GaugeSpotCheckItemsEntity> data = gaugeSpotCheckItemsRepository.list(gaugeSpotCheckItemsQueryEntity);
        InjectRelation.inject(data);
        return data;
    }

    @Override
    public List<GaugeSpotCheckItemsEntity> listAll() {
        return gaugeSpotCheckItemsRepository.listAll();
    }
}