package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.EquipmentYieldWarningEntity;
import cn.com.pinai.center.bean.entity.EquipmentYieldWarningQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;
/**
* <p>
* 设备良率预警 数据操作层
* </p>
*
* @author linpl
* @since 2022-02-22 09:51:48
*/
public interface EquipmentYieldWarningRepository {

    boolean add(EquipmentYieldWarningEntity equipmentYieldWarningEntity);

    PageResult<EquipmentYieldWarningEntity> pageQuery(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity, PageQueryEntity pageQueryEntity);

    Long count(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity);

    List<EquipmentYieldWarningEntity> list(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity);

    EquipmentYieldWarningEntity getLast(String equipmentId);
}