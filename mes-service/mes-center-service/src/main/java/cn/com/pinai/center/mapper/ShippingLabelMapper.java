package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.ShippingLabelDO;
import cn.com.pinai.center.bean.entity.PdaShippingLabelQueryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;


public interface ShippingLabelMapper extends BaseMapper<ShippingLabelDO> {

    /**
     * 获取总发货量
     * @param timeIntervalEntity
     * @return
     */
    Integer countByDate(PdaShippingLabelQueryEntity pdaShippingLabelQueryEntity);
}
