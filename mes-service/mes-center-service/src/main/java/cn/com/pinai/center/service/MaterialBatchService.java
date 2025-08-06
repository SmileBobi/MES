package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.MaterialBatchCacheOutput;
import cn.com.pinai.center.bean.entity.MaterialBatchEntity;
import cn.com.pinai.center.bean.entity.MaterialBatchQueryEntity;
import cn.com.pinai.center.bean.entity.MaterialBatchSwitchEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * <p>
 * 物料产品批次表 服务类
 * </p>
 *
 * @author pinai
 * @since 2023-05-25 17:26:41
 */
public interface MaterialBatchService {
    void add(MaterialBatchEntity materialBatchEntity);

    void edit(MaterialBatchEntity materialBatchEntity);

    PageResult<MaterialBatchEntity> pageQuery(MaterialBatchQueryEntity materialBatchQueryEntity, PageQueryEntity
            pageQueryEntity);

    void delete(Integer materialBatchId);

    MaterialBatchCacheOutput getByMaterialCode(String equipment, String materialCode);

    MaterialBatchCacheOutput switchTcoLot(MaterialBatchSwitchEntity materialBatchSwitchEntity);

    MaterialBatchEntity getOneByCode(String materialCode);
}
