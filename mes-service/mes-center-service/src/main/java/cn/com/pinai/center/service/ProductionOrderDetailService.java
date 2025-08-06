package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ProductionOrderDetailEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderDetailQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
* <p>
* 订单产品明细表 服务类
* </p>
*
* @author linpl
* @since 2022-01-17 13:54:43
*/
public interface ProductionOrderDetailService  {
    void add(ProductionOrderDetailEntity productionOrderDetailEntity);

    void edit(ProductionOrderDetailEntity productionOrderDetailEntity);

    PageResult<ProductionOrderDetailEntity> pageQuery(ProductionOrderDetailQueryEntity productionOrderDetailQueryEntity, PageQueryEntity
            pageQueryEntity);

    Integer getPassingNumber(String orderId,String equipmentId);

    /**
     * 获取订单工序详情
     * @param orderId 订单编号
     * @param equipmentId 设备编号
     * @return
     */
    ProductionOrderDetailEntity getReportWorkingProcedureDetail(String orderId,String equipmentId);

    Integer getPassingNumById(String id);
}
