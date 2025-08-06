package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.BadOutput;
import cn.com.pinai.center.bean.api.resp.ManageKanbanOutput;
import cn.com.pinai.center.bean.api.resp.TrendOutput;
import cn.com.pinai.center.bean.entity.EquipmentDowntimeHandleEntity;
import cn.com.pinai.center.bean.entity.ManageKanbanEntity;
import cn.com.pinai.center.bean.entity.ManageKanbanQueryEntity;
import cn.com.pinai.center.converter.ManageKanbanConverter;
import cn.com.pinai.center.service.ManageKanbanService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* 管理看板配置表 前端控制器
* </p>
*
* @author pinai
* @since 2022-12-14 16:04:19
*/
@RestController
@RequestMapping("manageKanban")
@Slf4j
@Api(tags = "管理层看板管理")
public class ManageKanbanController {

    @Resource
    private ManageKanbanService manageKanbanService;
    @Resource
    private ManageKanbanConverter manageKanbanConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated ManageKanbanAddReq manageKanbanAddReq) {
        ManageKanbanEntity manageKanbanEntity = manageKanbanConverter.manageKanbanDOAddToEntity
(manageKanbanAddReq);
        manageKanbanService.add(manageKanbanEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated ManageKanbanEditReq manageKanbanEditReq) {
        ManageKanbanEntity manageKanbanEntity = manageKanbanConverter.manageKanbanDOEditToEntity(manageKanbanEditReq);
        manageKanbanService.edit(manageKanbanEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<ManageKanbanOutput>> pageQuery(@RequestBody @Validated ManageKanbanPageQueryReq
manageKanbanPageQueryReq) {
        ManageKanbanQueryEntity manageKanbanQueryEntity = manageKanbanConverter.manageKanbanDOQueryToEntity(manageKanbanPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(manageKanbanPageQueryReq.getPageIndex(), manageKanbanPageQueryReq.getPageSize());
        PageResult<ManageKanbanEntity> pageResult = manageKanbanService.pageQuery(manageKanbanQueryEntity,
pageQueryEntity);
        PageResult<ManageKanbanOutput> result = manageKanbanConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

    @ApiOperation(value = "机种产量编辑")
    @PostMapping(value = "modelOutputHandle")
    public Response modelOutputHandle(@RequestBody @Validated ModelOutputHandleReq modelOutputHandleReq) {
        return manageKanbanService.modelOutputHandle(modelOutputHandleReq.getMachineTypes());
    }

    @ApiOperation(value = "管理层看板查询")
    @PostMapping(value = "manageKanbanQuery")
    public Response manageKanbanQuery(@RequestBody @Validated ManageKanbanQueryReq manageKanbanQueryReq) {
        ManageKanbanQueryEntity queryEntity = manageKanbanConverter.manageKanbanQueryReqToEntity(manageKanbanQueryReq);
        return manageKanbanService.manageKanbanQuery(queryEntity);
    }

    @ApiOperation(value = "管理层看板查询--设备宕机次数统计")
    @PostMapping(value = "downTimeQuery")
    public Response<Integer> downTimeQuery(@RequestBody @Validated DownTimeReq downTimeReq) {
        return manageKanbanService.downTimeQuery(downTimeReq);
    }

    @ApiOperation(value = "管理层看板查询--产量达成率")
    @PostMapping(value = "productionAttainmentRate")
    public Response<String> productionAttainmentRate(@RequestBody @Validated DownTimeReq downTimeReq) {
        return manageKanbanService.productionAttainmentRate(downTimeReq);
    }

    @ApiOperation(value = "管理层看板查询--产量达成率趋势")
    @PostMapping(value = "productionAttainmentRateTrend")
    public Response<List<TrendOutput>> productionAttainmentRateTrend(@RequestBody @Validated DownTimeReq downTimeReq) {
        return manageKanbanService.productionAttainmentRateTrend(downTimeReq);
    }

    @ApiOperation(value = "管理层看板查询--不良统计")
    @PostMapping(value = "badStatistics")
    public Response<List<BadOutput>> badStatistics(@RequestBody @Validated DownTimeReq downTimeReq) {
        return manageKanbanService.badStatistics(downTimeReq);
    }


    @ApiOperation(value = "产品产量编辑")
    @PostMapping(value = "productOutputHandle")
    public Response productOutputHandle(@RequestBody @Validated ProductOutputHandleReq modelOutputHandleReq) {
        return manageKanbanService.productOutputHandle(modelOutputHandleReq.getMaterials());
    }

    @ApiOperation(value = "机种产量趋势编辑")
    @PostMapping(value = "modelOutputTrendHandle")
    public Response modelOutputTrendHandle(@RequestBody @Validated ModelOutputHandleReq modelOutputTrendHandleReq) {
        return manageKanbanService.modelOutputTrendHandle(modelOutputTrendHandleReq.getMachineTypes());
    }

    @ApiOperation(value = "设备宕机次数编辑")
    @PostMapping(value = "equipmentDowntimeHandle")
    public Response equipmentDowntimeHandle(@RequestBody @Validated EquipmentDowntimeHandleReq equipmentDowntimeHandleReq) {
        EquipmentDowntimeHandleEntity entity = manageKanbanConverter.equipmentDowntimeHandleReqToEntity(equipmentDowntimeHandleReq);
        return manageKanbanService.equipmentDowntimeHandle(entity);
    }

    @ApiOperation(value = "产品达成率编辑")
    @PostMapping(value = "achievementRateHandle")
    public Response achievementRateHandle(@RequestParam("machineTypeId") String machineTypeId) {
        return manageKanbanService.achievementRateHandle(machineTypeId);
    }

    @ApiOperation(value = "产品达成率趋势编辑")
    @PostMapping(value = "productAchievementRateTrendHandle")
    public Response productAchievementRateTrendHandle(@RequestBody @Validated ModelOutputHandleReq modelOutputHandleReq) {
        return manageKanbanService.productAchievementRateTrendHandle(modelOutputHandleReq.getMachineTypes());
    }

    @ApiOperation(value = "机种不良编辑")
    @PostMapping(value = "poorHandle")
    public Response poorHandle(@RequestParam("machineTypeId") String machineTypeId) {
        return manageKanbanService.poorHandle(machineTypeId);
    }
}