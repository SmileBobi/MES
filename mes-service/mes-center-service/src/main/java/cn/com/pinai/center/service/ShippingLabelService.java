package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.PdaShippingLabelQueryEntity;
import cn.com.pinai.center.bean.entity.ShippingLabelEntity;
import cn.com.pinai.center.bean.entity.ShippingLabelQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * pda出货标签追溯服务
 *
 * @author ljzhong
 * @date 2022/06/22
 */
public interface ShippingLabelService {

    Integer add(ShippingLabelEntity shippingLabelEntity, Integer accomplishQuantity, Integer total);


    PageResult<ShippingLabelEntity> pageQuery(ShippingLabelQueryEntity shippingLabelQueryEntity, PageQueryEntity pageQueryEntity);

    List<ShippingLabelEntity> listQuery(ShippingLabelQueryEntity entity, PageQueryEntity pageQueryEntity);

    Integer countByDate(PdaShippingLabelQueryEntity pdaShippingLabelQueryEntity);
}
