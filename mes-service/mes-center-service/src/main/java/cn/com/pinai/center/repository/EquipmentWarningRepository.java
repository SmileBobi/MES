package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface EquipmentWarningRepository {

    boolean add(EquipmentWarningEntity entity);

    EquipmentWarningEntity getOneById(Long id);

    PageResult<EquipmentWarningEntity> pageQuery(EquipmentWarningQueryEntity entity, PageQueryEntity pageQueryEntity);

    List<EquipmentWarningEntity> queryAll();

    List<EquipmentWarningEntity> listAll(EquipmentWarningQueryEntity entity);
}
