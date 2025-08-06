package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ProductionOrderDetailEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderDetailQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 订单产品明细表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-01-17 13:54:43
 */
public interface ProductionOrderDetailRepository {

    boolean delete(String orderId);

    boolean add(ProductionOrderDetailEntity productionOrderDetailEntity);

    boolean edit(ProductionOrderDetailEntity productionOrderDetailEntity);

    PageResult<ProductionOrderDetailEntity> pageQuery(ProductionOrderDetailQueryEntity productionOrderDetailQueryEntity, PageQueryEntity pageQueryEntity);

    List<ProductionOrderDetailEntity> list(ProductionOrderDetailQueryEntity productionOrderDetailQueryEntity);

    boolean saveBatch(List<ProductionOrderDetailEntity> orderDetailEntities);

    ProductionOrderDetailEntity getDetailByOrderIdAndProcessCode(String orderId, String processCode);

    boolean increOkQty(String orderId, String processCode, int finishNum);

    boolean increNgQty(String orderId, String processCode, int finishNum);

    ProductionOrderDetailEntity getProcessOkNumber(String orderId, String workProcessCode);

    boolean decreOkQty(String orderId, String processCode, int qty);

    boolean decreNgQty(String orderId, String processCode, int qty);

    List<ProductionOrderDetailEntity> orderDetailPlan(String orderId);

    Integer getPassingNumById(String id);

    boolean delById(Long id);

    boolean decreOkQtyBatch(String orderId, List<String> procedureCodeList, int size);
}