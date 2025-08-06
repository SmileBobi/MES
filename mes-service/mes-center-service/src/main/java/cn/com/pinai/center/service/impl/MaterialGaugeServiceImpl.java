package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.repository.GaugeRepository;
import cn.com.pinai.center.repository.MaterialGaugeRepository;
import cn.com.pinai.center.repository.MaterialRepository;
import cn.com.pinai.center.service.MaterialGaugeService;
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
* 料号与磨具关系表 服务实现类
* </p>
*
* @author pinai
* @since 2024-06-21 10:07:38
*/
@Service
public class MaterialGaugeServiceImpl implements MaterialGaugeService {

    @Resource
    private MaterialGaugeRepository materialGaugeRepository;

    @Resource
    private MaterialRepository materialRepository;

    @Resource
    private GaugeRepository gaugeRepository;

    @Resource
    private UserFeign userFeign;

    @Override
    public void add(MaterialGaugeEntity materialGaugeEntity) {
        // TODO:校验重复、生成序列号
        MaterialGaugeEntity entity = materialGaugeRepository.getEntityByMaterialCodeAndGaugeCode(materialGaugeEntity.getMaterialCode(),materialGaugeEntity.getGaugeCode());
        Assert.isNull(entity, GaugeResponseCode.MATERIAL_GAUGE_EXISTED);

        MaterialEntity byCode = materialRepository.getByCode(materialGaugeEntity.getMaterialCode());
        materialGaugeEntity.setMaterialName(byCode.getName());

        GaugeEntity entityByGaugeCode = gaugeRepository.getEntityByGaugeCode(materialGaugeEntity.getGaugeCode());
        materialGaugeEntity.setGaugeName(entityByGaugeCode.getGaugeName());

        materialGaugeRepository.add(materialGaugeEntity);
    }

    @Override
    public void edit(MaterialGaugeEntity materialGaugeEntity) {
        materialGaugeRepository.edit(materialGaugeEntity);
    }

    @Override
    public PageResult<MaterialGaugeEntity> pageQuery(MaterialGaugeQueryEntity materialGaugeQueryEntity, PageQueryEntity
    pageQueryEntity) {
        if (StrUtil.isNotBlank(materialGaugeQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), materialGaugeQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                materialGaugeQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<MaterialGaugeEntity> pageResult = materialGaugeRepository.pageQuery(materialGaugeQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public Boolean deleteById(Long id) {
        return materialGaugeRepository.deleteById(id);
    }

    @Override
    public List<MaterialGaugeEntity> getListByMaterialCode(String materialCode,String gaugeCode) {
        return materialGaugeRepository.getListByMaterialCode(materialCode,gaugeCode);
    }
}