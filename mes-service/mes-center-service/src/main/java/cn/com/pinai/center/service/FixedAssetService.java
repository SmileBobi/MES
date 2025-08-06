package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.FixedAssetEntity;
import cn.com.pinai.center.bean.entity.FixedAssetQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

/**
* <p>
* 固定资产表 服务类
* </p>
*
* @author pinai
* @since 2023-12-26 16:19:01
*/
public interface FixedAssetService {
    void add(FixedAssetEntity fixedAssetEntity);

    void edit(FixedAssetEntity fixedAssetEntity);

    PageResult<FixedAssetEntity> pageQuery(FixedAssetQueryEntity fixedAssetQueryEntity, PageQueryEntity
            pageQueryEntity);

    Response importSave(FixedAssetEntity entity, Integer importType);
}
