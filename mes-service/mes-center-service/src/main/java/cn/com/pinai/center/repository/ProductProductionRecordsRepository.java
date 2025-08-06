package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ProductProductionRecordsEntity;
import cn.com.pinai.center.bean.entity.ProductProductionRecordsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;
/**
* <p>
* 产品生产记录表 数据操作层
* </p>
*
* @author qek
* @since 2022-03-15 14:23:26
*/
public interface ProductProductionRecordsRepository {

    boolean add(ProductProductionRecordsEntity productProductionRecordsEntity);

    boolean edit(ProductProductionRecordsEntity productProductionRecordsEntity);

    PageResult<ProductProductionRecordsEntity> pageQuery(ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity, PageQueryEntity pageQueryEntity);

    List<ProductProductionRecordsEntity> list(ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity);

    Long count(ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity);

    ProductProductionRecordsEntity getOne(String materialProductCode);

    boolean delete(String materialProductCode);

    boolean updateUnbindSign(String materialProductionCode);

    boolean updateUnbindSignBatch(List<String> collect);
}