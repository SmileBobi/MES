package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsQueryEntity;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.repository.GaugeUpkeepItemsRepository;
import cn.com.pinai.center.service.GaugeUpkeepItemsService;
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
public class GaugeUpkeepItemsServiceImpl implements GaugeUpkeepItemsService {

    @Resource
    private GaugeUpkeepItemsRepository gaugeUpkeepItemsRepository;

    @Resource
    private UserFeign userFeign;

    @Override
    public boolean delete(int id) {
        return gaugeUpkeepItemsRepository.del(id);
    }

    @Override
    public boolean add(GaugeUpkeepItemsEntity gaugeUpkeepItemsEntity) {
        GaugeUpkeepItemsEntity entity = gaugeUpkeepItemsRepository.getEntityByContent(gaugeUpkeepItemsEntity.getContent());
        Assert.isNull(entity, GaugeResponseCode.GAUGE_UPKEEP_CONTENT_EXISTED, gaugeUpkeepItemsEntity.getContent());
        return gaugeUpkeepItemsRepository.add(gaugeUpkeepItemsEntity);
    }

    @Override
    public boolean edit(GaugeUpkeepItemsEntity gaugeUpkeepItemsEntity) {
        return gaugeUpkeepItemsRepository.edit(gaugeUpkeepItemsEntity);
    }


    @Override
    public PageResult<GaugeUpkeepItemsEntity> pageQuery(GaugeUpkeepItemsQueryEntity gaugeUpkeepItemsQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(gaugeUpkeepItemsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), gaugeUpkeepItemsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                gaugeUpkeepItemsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<GaugeUpkeepItemsEntity> pageResult = gaugeUpkeepItemsRepository.pageQuery(gaugeUpkeepItemsQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<GaugeUpkeepItemsEntity> listQuery(GaugeUpkeepItemsQueryEntity gaugeUpkeepItemsQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(gaugeUpkeepItemsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), gaugeUpkeepItemsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                gaugeUpkeepItemsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<GaugeUpkeepItemsEntity> data = gaugeUpkeepItemsRepository.list(gaugeUpkeepItemsQueryEntity);
        InjectRelation.inject(data);
        return data;
    }

    @Override
    public List<GaugeUpkeepItemsEntity> listAll() {
        return gaugeUpkeepItemsRepository.listAll();
    }
}