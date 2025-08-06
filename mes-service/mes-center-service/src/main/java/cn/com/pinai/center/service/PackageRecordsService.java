package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.BoxNumberManagementEntity;
import cn.com.pinai.center.bean.entity.PackageRecordsEntity;
import cn.com.pinai.center.bean.entity.PackageRecordsGenerateEntity;
import cn.com.pinai.center.bean.entity.PackageRecordsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

/**
* <p>
*  服务类
* </p>
*
* @author pinai
* @since 2022-04-21 10:03:33
*/
public interface PackageRecordsService  {
    void add(PackageRecordsEntity packageRecordsEntity);

    void edit(PackageRecordsEntity packageRecordsEntity);

    PageResult<PackageRecordsEntity> pageQuery(PackageRecordsQueryEntity packageRecordsQueryEntity, PageQueryEntity
            pageQueryEntity);

    List<PackageRecordsEntity> getUndonePackageCode();

    List<PackageRecordsEntity> allPackageCode();

    PackageRecordsEntity getRecordsByPackageCode(String packageCode);

    List<PackageRecordsEntity> getUndonePackageCodeByMaterialCode(String materialCode);

    void editRecordsStatus(BoxNumberManagementEntity entity);

    String generatorPackageRecords(PackageRecordsGenerateEntity packageRecordsGenerateEntity);
}
