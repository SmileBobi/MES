package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.PackageMaterialCheckEntity;
import cn.com.pinai.center.bean.entity.PackageMaterialCheckQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

public interface PackageMaterialCheckRepository {

    void add(PackageMaterialCheckEntity packageMaterialCheckEntity);

    void edit(PackageMaterialCheckEntity packageMaterialCheckEntity);

    void delete(String serialNumber);

    PageResult<PackageMaterialCheckEntity> pageQuery(PackageMaterialCheckQueryEntity packageMaterialCheckQueryEntity, PageQueryEntity pageQueryEntity);

    PackageMaterialCheckEntity getOne(String serialNumber, String innerBoxLabel);
}
