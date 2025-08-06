package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.EquipmentOperationFeign;
import cn.com.pinai.center.bean.api.req.EquipmentOperationAddReq;
import cn.com.pinai.center.bean.api.resp.EquipmentOperationOutput;
import cn.com.pinai.core.annotation.LogAnnotation;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import cn.com.pinai.center.bean.api.req.EquipmentOperationEditReq;
import cn.com.pinai.center.service.EquipmentOperationService;
import cn.com.pinai.center.bean.api.req.EquipmentOperationPageQueryReq;
import cn.com.pinai.center.bean.entity.EquipmentOperationEntity;
import cn.com.pinai.center.bean.entity.EquipmentOperationQueryEntity;
import cn.com.pinai.center.converter.EquipmentOperationConverter;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author
 * @since 2022-01-11 20:06:35
 */
@RestController
@RequestMapping("equipmentOperation")
@Api(tags = "设备运行控制器")
public class EquipmentOperationController implements EquipmentOperationFeign {

    @Resource
    private EquipmentOperationService equipmentOperationService;

    @Resource
    private EquipmentOperationConverter equipmentOperationConverter;


    @Override
    @LogAnnotation
    public Response<EquipmentOperationOutput> create(EquipmentOperationAddReq operationAddReq) {
        EquipmentOperationEntity equipmentOperationEntity = equipmentOperationConverter.equipmentOperationDOAddToEntity(operationAddReq);
        EquipmentOperationEntity add = equipmentOperationService.add(equipmentOperationEntity);
        EquipmentOperationOutput output = equipmentOperationConverter.entityToOut(add);
        return Response.ok(output);
    }


    @Override
    @LogAnnotation
    public Response unbind(String operationId) {
        equipmentOperationService.equipmentUnbind(operationId);
        return Response.OK_VOID;
    }

    @Override
    public Response<EquipmentOperationOutput> getEquipmentOperationByUserId(String userId) {
        return Response.ok(equipmentOperationConverter.entityToOut(equipmentOperationService.getEquipmentOperationByUserId(userId)));
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated EquipmentOperationEditReq equipmentOperationEditReq) {
        EquipmentOperationEntity equipmentOperationEntity = equipmentOperationConverter.equipmentOperationDOEditToEntity(equipmentOperationEditReq);
        equipmentOperationService.edit(equipmentOperationEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<EquipmentOperationOutput>> pageQuery(@RequestBody @Validated EquipmentOperationPageQueryReq equipmentOperationPageQueryReq) {
        EquipmentOperationQueryEntity equipmentOperationQueryEntity = equipmentOperationConverter.equipmentOperationDOQueryToEntity(equipmentOperationPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(equipmentOperationPageQueryReq.getPageIndex(), equipmentOperationPageQueryReq.getPageSize());
        PageResult<EquipmentOperationEntity> pageResult = equipmentOperationService.pageQuery(equipmentOperationQueryEntity,
                pageQueryEntity);
        PageResult<EquipmentOperationOutput> result = equipmentOperationConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}