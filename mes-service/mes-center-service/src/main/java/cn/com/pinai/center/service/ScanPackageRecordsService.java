package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
*  服务类
* </p>
*
* @author pinai
* @since 2022-04-21 10:03:33
*/
public interface ScanPackageRecordsService {
    void add(ScanPackageRecordsEntity packageRecordsEntity);

    void edit(ScanPackageRecordsEntity packageRecordsEntity);

    PageResult<ScanPackageRecordsEntity> pageQuery(ScanPackageRecordsQueryEntity packageRecordsQueryEntity, PageQueryEntity
            pageQueryEntity);

    ScanPackageRecordsEntity getRecordsByPackageCode(String packageCode);

    List<ScanPackageRecordsEntity> getUndonePackageCodeByMaterialCode(String materialCode);

}
