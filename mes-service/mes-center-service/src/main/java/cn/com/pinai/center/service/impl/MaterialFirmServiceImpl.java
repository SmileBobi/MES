package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.resp.MaterialFirmOutInfo;
import cn.com.pinai.center.bean.entity.MaterialFirmEntity;
import cn.com.pinai.center.bean.entity.MaterialFirmQueryEntity;
import cn.com.pinai.center.constant.MaterialFirmResponseCode;
import cn.com.pinai.center.converter.MaterialFirmConverter;
import cn.com.pinai.center.repository.MaterialFirmRepository;
import cn.com.pinai.center.service.MaterialFirmService;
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

@Service
public class MaterialFirmServiceImpl implements MaterialFirmService {

    @Resource
    private MaterialFirmRepository materialFirmRepository;
    @Resource
    private MaterialFirmConverter materialFirmConverter;
    @Resource
    private UserFeign userFeign;

    @Override
    public boolean add(MaterialFirmEntity materialFirmEntity) {
        // 校验重复
        MaterialFirmEntity entity = materialFirmRepository.getOne(materialFirmEntity.getMaterialCode(), materialFirmEntity.getFirm());
        Assert.isNull(entity, MaterialFirmResponseCode.DATA_IS_EXIST);
        return materialFirmRepository.add(materialFirmEntity);
    }

    @Override
    public boolean edit(MaterialFirmEntity materialFirmEntity) {
        // 校验重复
        MaterialFirmEntity entity = materialFirmRepository.getOneById(materialFirmEntity.getId());
        if (!materialFirmEntity.getMaterialCode().equals(entity.getMaterialCode()) || !materialFirmEntity.getFirm().equals(entity.getFirm())) {
            // 校验重复
            entity = materialFirmRepository.getOne(materialFirmEntity.getMaterialCode(), materialFirmEntity.getFirm());
            Assert.isNull(entity, MaterialFirmResponseCode.DATA_IS_EXIST);
        }
        return materialFirmRepository.edit(materialFirmEntity);
    }

    @Override
    public boolean delete(String id) {
        return materialFirmRepository.delete(id);
    }

    @Override
    public PageResult<MaterialFirmEntity> pageQuery(MaterialFirmQueryEntity materialFirmQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(materialFirmQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), materialFirmQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                materialFirmQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<MaterialFirmEntity> pageResult = materialFirmRepository.pageQuery(materialFirmQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<MaterialFirmOutInfo> listByMaterialCode(String materialCode) {
        return materialFirmConverter.entitiesToOutList(materialFirmRepository.listByMaterialCode(materialCode));
    }

    @Override
    public List<MaterialFirmOutInfo> listAllFirms() {
        return materialFirmConverter.entitiesToOutList(materialFirmRepository.listAllFirms());
    }
}
