package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.PrWpEquipmentEntity;
import cn.com.pinai.center.bean.entity.PrWpEquipmentQueryEntity;
import cn.com.pinai.center.bean.entity.PrWpEquipmentQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
* <p>
*  服务类
* </p>
*
* @author 
* @since 2022-01-10 14:29:42
*/
public interface PrWpEquipmentService {
    void add(PrWpEquipmentEntity prWpEquipmentEntity);

    void edit(PrWpEquipmentEntity prWpEquipmentEntity);

    PageResult<PrWpEquipmentEntity> pageQuery(PrWpEquipmentQueryEntity tPrWpEquipmentQueryEntity, PageQueryEntity
            pageQueryEntity);
}
