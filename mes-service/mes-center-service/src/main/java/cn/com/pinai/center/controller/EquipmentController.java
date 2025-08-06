package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.CheckReq;
import cn.com.pinai.center.bean.api.req.EquipmentAddReq;
import cn.com.pinai.center.bean.api.req.EquipmentEditReq;
import cn.com.pinai.center.bean.api.req.EquipmentQueryReq;
import cn.com.pinai.center.bean.entity.CheckEntity;
import cn.com.pinai.center.bean.entity.EquipmentEntity;
import cn.com.pinai.center.bean.entity.EquipmentQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.converter.CheckConverter;
import cn.com.pinai.center.converter.EquipmentConverter;
import cn.com.pinai.center.service.EquipmentServiceI;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.req.BatchRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.BatchHelper;
import cn.com.pinai.user.api.resp.EquipmentOutInfo;
import cn.com.pinai.user.feign.EquipmentFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 机器类型的控制器
 *
 * @author pinai
 * @date 2021/12/21
 */
@RestController
@RequestMapping(value = "equipment")
@Slf4j
@Api(tags = "设备管理")
public class EquipmentController implements EquipmentFeign {

    @Autowired
    private EquipmentServiceI equipmentService;

    @Resource
    private EquipmentConverter equipmentConverter;

    @Resource
    private BatchHelper batchHelper;

    @Resource
    private CheckConverter checkConverter;

    @Override
    public Response getOutInfoByEquipmentId(String equipmentId) {
        return Response.ok(equipmentConverter.entityToOut(equipmentService.getEquipmentByEquipmentId(equipmentId)));
    }

    @GetMapping("getMayBindEquipment")
    public Response<List<EquipmentOutInfo>> getMayBindEquipment() {
        List<EquipmentEntity> entityList = equipmentService.getMayBindEquipment();
        return Response.ok(equipmentConverter.entitiesToOutList(entityList));
    }

    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@Validated @RequestBody EquipmentAddReq req) {
        EquipmentEntity entity = equipmentConverter.addReqToEntity(req);
        equipmentService.add(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@Validated @RequestBody EquipmentEditReq req) {
        EquipmentEntity entity = equipmentConverter.editReqToEntity(req);
        equipmentService.edit(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam("equipmentId") String equipmentId) {
        equipmentService.delete(equipmentId);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    public Response<PageResult<EquipmentOutInfo>> pageQuery(@Validated @RequestBody EquipmentQueryReq req) {
        EquipmentQueryEntity entity = equipmentConverter.queryToEntity(req);
        PageResult<EquipmentEntity> pageResult = equipmentService.pageQuery(entity);
        return Response.ok(equipmentConverter.pageEntityToPageOut(pageResult));
    }

    @PostMapping(value = "batchHandle")
    @LogAnnotation
    public Response batchHandle(@RequestBody @Validated BatchRequest req) {
        BatchEntity batchEntity = equipmentConverter.batchToEntity(req);
        BatchHandleEntity handleEntity = batchHelper.handler(BatchTypeEnum.EQUIPMENT.getType(), batchEntity);
        return Response.ok(handleEntity);
    }

    @GetMapping(value = "queryAll")
    public Response<List<EquipmentOutInfo>> queryAll() {
        List<EquipmentEntity> pageResult = equipmentService.queryAll();
        return Response.ok(equipmentConverter.entitiesToOutList(pageResult));
    }

    @GetMapping(value = "listAvailable")
    @ApiOperation(value = "获取所有可用（已审核）设备")
    public Response<List<EquipmentOutInfo>> listAvailable() {
        List<EquipmentEntity> equipmentEntities = equipmentService.listAvailable();
        return Response.ok(equipmentConverter.entitiesToOutList(equipmentEntities));
    }

    @PostMapping(value = "check")
    public Response check(@RequestBody @Validated CheckReq req) {
        CheckEntity checkEntity = checkConverter.checkReqToEntity(req);
        return equipmentService.check(checkEntity);
    }

    @PostMapping(value = "listAvailableByMachineType")
    @ApiOperation(value = "返回机种对应所有可用（已审核）设备")
    public Response<List<EquipmentOutInfo>> listAvailableByMachineType(@RequestParam(value = "machineTypeId") String machineTypeId) {
        List<EquipmentEntity> equipmentEntities = equipmentService.listAvailableByMachineType(machineTypeId);
        return Response.ok(equipmentConverter.entitiesToOutList(equipmentEntities));
    }

    @GetMapping(value = "listLaserWeldAvailable")
    @ApiOperation(value = "获取所有可用（已审核）激光焊接设备")
    public Response<List<EquipmentOutInfo>> listLaserWeldAvailable() {
        List<EquipmentEntity> equipmentEntities = equipmentService.listLaserWeldAvailable();
        return Response.ok(equipmentConverter.entitiesToOutList(equipmentEntities));
    }
    @GetMapping(value = "listCCDAvailable")
    @ApiOperation(value = "获取所有可用（已审核）激光焊接设备")
    public Response<List<EquipmentOutInfo>> listCCDAvailable() {
        List<EquipmentEntity> equipmentEntities = equipmentService.listCCDAvailable();
        return Response.ok(equipmentConverter.entitiesToOutList(equipmentEntities));
    }

    @GetMapping("getOneByEquipmentId")
    @ApiOperation(value = "获取单个已审核的设备信息")
    public Response<EquipmentOutInfo> getOneByEquipmentId(@RequestParam("equipmentId") String equipmentId) {
        EquipmentOutInfo equipmentOutInfo = equipmentConverter.entityToOut(equipmentService.getEquipmentByEquipmentId(equipmentId));
        Assert.notNull(equipmentOutInfo, BasicDataResponseCode.EQUIPMENT_IS_NULL, equipmentId);
        return Response.ok(equipmentOutInfo);
    }
}
