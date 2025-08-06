package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ProductionErrorEntity;
import cn.com.pinai.center.bean.entity.ProductionErrorQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 生产异常原因表 服务类
* </p>
*
* @author linpl
* @since 2022-04-21 14:53:46
*/
public interface ProductionErrorService  {
    void add(ProductionErrorEntity productionErrorEntity);

    void edit(ProductionErrorEntity productionErrorEntity);

    PageResult<ProductionErrorEntity> pageQuery(ProductionErrorQueryEntity productionErrorQueryEntity, PageQueryEntity
            pageQueryEntity);

    void delete(String errorCode);

    void audit(String errorCode);

    void cancelAudit(String errorCode);

    List<ProductionErrorEntity> queryErrorListByReason(String errorReason);
}
