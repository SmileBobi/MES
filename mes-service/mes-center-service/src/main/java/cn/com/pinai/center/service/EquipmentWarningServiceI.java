package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;

public interface EquipmentWarningServiceI {

    void add(EquipmentWarningEntity entity);

    PageResult<EquipmentWarningEntity> pageQuery(EquipmentWarningQueryEntity entity, PageQueryEntity pageQueryEntity);

    List<EquipmentWarningEntity> queryAll();

    List<EquipmentWarningEntity> listQuery(EquipmentWarningQueryEntity entity);

    EquipmentWarningEntity getOneById(Long id);

}
