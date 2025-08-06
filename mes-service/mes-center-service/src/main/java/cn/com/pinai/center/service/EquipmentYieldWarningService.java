package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.EquipmentYieldWarningEntity;
import cn.com.pinai.center.bean.entity.EquipmentYieldWarningQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 设备良率预警 服务类
 * </p>
 *
 * @author linpl
 * @since 2022-02-22 09:51:48
 */
public interface EquipmentYieldWarningService {
    void add(EquipmentYieldWarningEntity equipmentYieldWarningEntity);

    EquipmentYieldWarningEntity getLast(String equipmentId);

    PageResult<EquipmentYieldWarningEntity> pageQuery(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity, PageQueryEntity pageQueryEntity);

    Long getWarningTotal(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity);

    List<EquipmentYieldWarningEntity> list(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity);
}
