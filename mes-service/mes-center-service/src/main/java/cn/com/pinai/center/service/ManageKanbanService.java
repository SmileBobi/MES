package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.DownTimeReq;
import cn.com.pinai.center.bean.api.resp.BadOutput;
import cn.com.pinai.center.bean.api.resp.TrendOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

/**
* <p>
* 生产看板配置表 服务类
* </p>
*
* @author pinai
* @since 2022-12-14 16:07:24
*/
public interface ManageKanbanService {
    void add(ManageKanbanEntity manageKanbanEntity);

    void edit(ManageKanbanEntity manageKanbanEntity);

    PageResult<ManageKanbanEntity> pageQuery(ManageKanbanQueryEntity manageKanbanQueryEntity, PageQueryEntity
            pageQueryEntity);

    Response modelOutputHandle(List<MachineTypeOutputEntity> machineTypes);

    Response productOutputHandle(List<ProductOutputEntity> materials);

    Response modelOutputTrendHandle(List<MachineTypeOutputEntity> machineTypes);

    Response equipmentDowntimeHandle(EquipmentDowntimeHandleEntity entity);

    Response achievementRateHandle(String machineTypeId);

    Response productAchievementRateTrendHandle(List<MachineTypeOutputEntity> machineTypes);

    Response poorHandle(String machineTypeId);

    Response manageKanbanQuery(ManageKanbanQueryEntity queryEntity);

    Response<Integer> downTimeQuery(DownTimeReq downTimeReq);

    Response<String> productionAttainmentRate(DownTimeReq downTimeReq);

    Response<List<TrendOutput>> productionAttainmentRateTrend(DownTimeReq downTimeReq);

    Response<List<BadOutput>> badStatistics(DownTimeReq downTimeReq);
}
