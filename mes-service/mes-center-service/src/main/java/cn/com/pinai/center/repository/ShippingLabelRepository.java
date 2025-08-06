package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.PdaShippingLabelQueryEntity;
import cn.com.pinai.center.bean.entity.ShippingLabelEntity;
import cn.com.pinai.center.bean.entity.ShippingLabelQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface ShippingLabelRepository {

    void add(ShippingLabelEntity shippingLabelEntity);


    PageResult<ShippingLabelEntity> pageQuery(ShippingLabelQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    ShippingLabelEntity geOneByFactoryCode(String factoryCode);

    List<ShippingLabelEntity> list(ShippingLabelQueryEntity shippingLabelQueryEntity);

    ShippingLabelEntity geOneByReelCode(String reelCode);

    Integer countByDate(PdaShippingLabelQueryEntity pdaShippingLabelQueryEntity);
}
