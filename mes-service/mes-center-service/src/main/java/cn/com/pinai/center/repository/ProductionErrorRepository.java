package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ProductionErrorEntity;
import cn.com.pinai.center.bean.entity.ProductionErrorQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;
/**
* <p>
* 生产异常原因表 数据操作层
* </p>
*
* @author linpl
* @since 2022-04-21 14:53:46
*/
public interface ProductionErrorRepository {

    boolean add(ProductionErrorEntity productionErrorEntity);

    boolean edit(ProductionErrorEntity productionErrorEntity);

    PageResult<ProductionErrorEntity> pageQuery(ProductionErrorQueryEntity productionErrorQueryEntity, PageQueryEntity pageQueryEntity);

    List<ProductionErrorEntity> list(ProductionErrorQueryEntity productionErrorQueryEntity);

    ProductionErrorEntity getOne(String errorCode);

    boolean delete(String errorCode);

    boolean audit(String errorCode);

    boolean cancelAudit(String errorCode);

    ProductionErrorEntity getByEntity(ProductionErrorEntity productionErrorEntity);

    ProductionErrorEntity getByCode(String errorCode);

    List<ProductionErrorEntity> queryErrorListByReason(String errorReason);
}