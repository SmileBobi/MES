package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ManageKanbanEntity;
import cn.com.pinai.center.bean.entity.ManageKanbanQueryEntity;
import cn.com.pinai.center.enums.ManageKanbanTypeEnum;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 生产看板配置表 数据操作层
* </p>
*
* @author pinai
* @since 2022-12-14 16:07:24
*/
public interface ManageKanbanRepository {

    boolean add(ManageKanbanEntity manageKanbanEntity);

    boolean edit(ManageKanbanEntity manageKanbanEntity, ManageKanbanTypeEnum manageKanbanTypeEnum);

    PageResult<ManageKanbanEntity> pageQuery(ManageKanbanQueryEntity manageKanbanQueryEntity, PageQueryEntity pageQueryEntity);

    List<ManageKanbanEntity> list(ManageKanbanQueryEntity manageKanbanQueryEntity);

    ManageKanbanEntity getManageKanbanEntityByUserId(String userId);
}