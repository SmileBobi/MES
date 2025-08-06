package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.PackageMaterialCheckEntity;
import cn.com.pinai.center.bean.entity.PackageMaterialCheckQueryEntity;
import cn.com.pinai.center.constant.MesLabelResponseCode;
import cn.com.pinai.center.repository.PackageMaterialCheckRepository;
import cn.com.pinai.center.service.PackageMaterialCheckService;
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
public class PackageMaterialCheckServiceImpl implements PackageMaterialCheckService {

    @Resource
    private PackageMaterialCheckRepository packageMaterialCheckRepository;
    @Resource
    private UserFeign userFeign;

    @Override
    public void add(PackageMaterialCheckEntity packageMaterialCheckEntity) {
        // 校验当前校验信息是否已存在
        PackageMaterialCheckEntity packageMaterialCheckOne = packageMaterialCheckRepository.getOne(packageMaterialCheckEntity.getSerialNumber(),packageMaterialCheckEntity.getInnerBoxLabel());
        Assert.isNull(packageMaterialCheckOne, MesLabelResponseCode.PACKAGE_LABEL_EXISTS, packageMaterialCheckEntity.getSerialNumber());
        packageMaterialCheckRepository.add(packageMaterialCheckEntity);
    }

    @Override
    public void edit(PackageMaterialCheckEntity packageMaterialCheckEntity) {
        packageMaterialCheckRepository.edit(packageMaterialCheckEntity);
    }

    @Override
    public void delete(String serialNumber) {
        packageMaterialCheckRepository.delete(serialNumber);
    }

    @Override
    public PageResult<PackageMaterialCheckEntity> pageQuery(PackageMaterialCheckQueryEntity packageMaterialCheckQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(packageMaterialCheckQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), packageMaterialCheckQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                packageMaterialCheckQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<PackageMaterialCheckEntity> pageResult = packageMaterialCheckRepository.pageQuery(packageMaterialCheckQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

}
