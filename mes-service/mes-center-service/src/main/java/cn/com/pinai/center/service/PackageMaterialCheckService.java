package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.PackageMaterialCheckEntity;
import cn.com.pinai.center.bean.entity.PackageMaterialCheckQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

public interface PackageMaterialCheckService {

    void add(PackageMaterialCheckEntity packageMaterialCheckEntity);

    void edit(PackageMaterialCheckEntity packageMaterialCheckEntity);

    void delete(String serialNumber);

    PageResult<PackageMaterialCheckEntity> pageQuery(PackageMaterialCheckQueryEntity packageMaterialCheckQueryEntity, PageQueryEntity pageQuery);

}
