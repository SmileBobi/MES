package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ProductProductionRecordsEntity;
import cn.com.pinai.center.bean.entity.ProductProductionRecordsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 产品生产记录表 服务类
* </p>
*
* @author qek
* @since 2022-03-15 14:23:26
*/
public interface ProductProductionRecordsService  {
    void add(ProductProductionRecordsEntity productProductionRecordsEntity);

    void edit(ProductProductionRecordsEntity productProductionRecordsEntity);

    PageResult<ProductProductionRecordsEntity> pageQuery(ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity, PageQueryEntity
            pageQueryEntity);

    Long count(ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity);

    boolean updateUnbindSign(String materialProductionCode);

    boolean updateUnbindSignBatch(List<String> collect);
}
