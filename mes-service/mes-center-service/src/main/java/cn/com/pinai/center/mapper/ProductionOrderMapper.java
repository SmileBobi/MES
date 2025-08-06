package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.ProductionOrderDO;
import cn.com.pinai.center.bean.entity.ProductionOrderPlanEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

public interface ProductionOrderMapper extends BaseMapper<ProductionOrderDO> {

    ProductionOrderPlanEntity getOrderPlanEntityByOrderId(String orderId);
}
