package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ShutdownCleanMaterialEquipmentQueryReq;
import cn.com.pinai.center.bean.api.resp.ShutdownCleanMaterialEquipmentOutInfo;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentQueryEntity;
import cn.com.pinai.center.constant.TcoFeedingRelationResponseCode;
import cn.com.pinai.center.converter.ShutdownCleanMaterialEquipmentConverter;
import cn.com.pinai.center.service.ShutdownCleanMaterialEquipmentService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotNull;

/**
 * 设备停机状态
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@RestController
@RequestMapping(value = "/shutdownCleanMaterialEquipment")
@Slf4j
@Api(tags = "设备停机状态管理")
public class ShutdownCleanMaterialEquipmentController {

    @Resource
    private ShutdownCleanMaterialEquipmentService shutdownCleanMaterialEquipmentService;
    @Resource
    private ShutdownCleanMaterialEquipmentConverter shutdownCleanMaterialEquipmentConverter;

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<ShutdownCleanMaterialEquipmentOutInfo>> pageQuery(@Validated @RequestBody ShutdownCleanMaterialEquipmentQueryReq req) {
        ShutdownCleanMaterialEquipmentQueryEntity entity = shutdownCleanMaterialEquipmentConverter.shutdownCleanMaterialEquipmentQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<ShutdownCleanMaterialEquipmentEntity> pageResult = shutdownCleanMaterialEquipmentService.pageQuery(entity, pageQueryEntity);
        PageResult<ShutdownCleanMaterialEquipmentOutInfo> page = shutdownCleanMaterialEquipmentConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @GetMapping(value = "getOneByEquipmentId")
    @ApiOperation(value = "根据设备ID获取停机状态")
    public Response<String> getOneByEquipmentId(@RequestParam(value = "equipmentId") @NotNull(message = "设备ID不能为空") String equipmentId) {
        ShutdownCleanMaterialEquipmentEntity oneByEquipmentId = shutdownCleanMaterialEquipmentService.getOneByEquipmentId(equipmentId);
        Assert.isFalse(ObjectUtil.isNull(oneByEquipmentId), TcoFeedingRelationResponseCode.CLEAN_MATERIAL_NOT_EXIST, equipmentId);
        return Response.ok(oneByEquipmentId.getStatus());
    }


}
