package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.resp.PrWpEquipmentOutput;
import cn.com.pinai.core.annotation.LogAnnotation;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import cn.com.pinai.center.bean.api.req.PrWpEquipmentAddReq;
import cn.com.pinai.center.bean.api.req.PrWpEquipmentEditReq;
import cn.com.pinai.center.service.PrWpEquipmentService;
import cn.com.pinai.center.bean.api.req.PrWpEquipmentPageQueryReq;
import cn.com.pinai.center.bean.entity.PrWpEquipmentEntity;
import cn.com.pinai.center.bean.entity.PrWpEquipmentQueryEntity;
import cn.com.pinai.center.converter.PrWpEquipmentConverter;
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
 * @since 2022-01-10 14:29:42
 */
@RestController
@RequestMapping("/center/prWpEquipment")
@Api(tags = "工艺路线工序设备")
public class PrWpEquipmentController {

    @Resource
    private PrWpEquipmentService prWpEquipmentService;
    @Resource
    private PrWpEquipmentConverter prWpEquipmentConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated PrWpEquipmentAddReq prWpEquipmentAddReq) {
        PrWpEquipmentEntity prWpEquipmentEntity = prWpEquipmentConverter.prWpEquipmentDOAddToEntity
                (prWpEquipmentAddReq);
        prWpEquipmentService.add(prWpEquipmentEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated PrWpEquipmentEditReq prWpEquipmentEditReq) {
        PrWpEquipmentEntity prWpEquipmentEntity = prWpEquipmentConverter.prWpEquipmentDOEditToEntity(prWpEquipmentEditReq);
        prWpEquipmentService.edit(prWpEquipmentEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<PrWpEquipmentOutput>> pageQuery(@RequestBody @Validated PrWpEquipmentPageQueryReq
                                                                       prWpEquipmentPageQueryReq) {
        PrWpEquipmentQueryEntity prWpEquipmentQueryEntity = prWpEquipmentConverter.prWpEquipmentDOQueryToEntity(prWpEquipmentPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(prWpEquipmentPageQueryReq.getPageIndex(), prWpEquipmentPageQueryReq.getPageSize());
        PageResult<PrWpEquipmentEntity> pageResult = prWpEquipmentService.pageQuery(prWpEquipmentQueryEntity,
                pageQueryEntity);
        PageResult<PrWpEquipmentOutput> result = prWpEquipmentConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}