package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.api.resp.PrWpEquipmentOutput;
import cn.com.pinai.center.bean.entity.PrWpEquipmentEntity;
import cn.com.pinai.center.bean.entity.PrWpEquipmentQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;
/**
* <p>
*  数据操作层
* </p>
*
* @author 
* @since 2022-01-10 14:29:42
*/
public interface PrWpEquipmentRepository {

    boolean add(PrWpEquipmentEntity prWpEquipmentEntity);

    boolean edit(PrWpEquipmentEntity prWpEquipmentEntity);

    PageResult<PrWpEquipmentEntity> pageQuery(PrWpEquipmentQueryEntity tPrWpEquipmentQueryEntity, PageQueryEntity pageQueryEntity);

    List<PrWpEquipmentEntity> list(PrWpEquipmentQueryEntity tPrWpEquipmentQueryEntity);

    List<PrWpEquipmentEntity> getEquipmentByCode(String processCode, String workProcedureCode);

    Boolean deleteByProcessCode(String code);

    Boolean addList(List<PrWpEquipmentEntity> equipmentEntities);
}