package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.TargetYieldAddReq;
import cn.com.pinai.center.bean.api.req.TargetYieldEditReq;
import cn.com.pinai.center.bean.api.req.TargetYieldPageQueryReq;
import cn.com.pinai.center.bean.api.resp.TargetYieldOutput;
import cn.com.pinai.center.bean.entity.TargetYieldEntity;
import cn.com.pinai.center.bean.entity.TargetYieldQueryEntity;
import cn.com.pinai.center.converter.TargetYieldConverter;
import cn.com.pinai.center.service.TargetYieldService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDate;

/**
 * <p>
 * 目标产量表 前端控制器
 * </p>
 *
 * @author linpl
 * @since 2022-03-10 10:08:01
 */
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/target")
// TODO:定义API
@Api(tags = "目标产量管理")
public class TargetYieldController {

    @Resource
    private TargetYieldService targetYieldService;
    @Resource
    private TargetYieldConverter targetYieldConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated TargetYieldAddReq targetYieldAddReq) {
        TargetYieldEntity targetYieldEntity = targetYieldConverter.targetYieldDOAddToEntity(targetYieldAddReq);
        targetYieldService.add(targetYieldEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated TargetYieldEditReq targetYieldEditReq) {
        TargetYieldEntity targetYieldEntity = targetYieldConverter.targetYieldDOEditToEntity(targetYieldEditReq);
        targetYieldService.edit(targetYieldEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<TargetYieldOutput>> pageQuery(@RequestBody @Validated TargetYieldPageQueryReq targetYieldPageQueryReq) {
        TargetYieldQueryEntity targetYieldQueryEntity = targetYieldConverter.targetYieldDOQueryToEntity(targetYieldPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(targetYieldPageQueryReq.getPageIndex(), targetYieldPageQueryReq.getPageSize());
        PageResult<TargetYieldEntity> pageResult = targetYieldService.pageQuery(targetYieldQueryEntity, pageQueryEntity);
        PageResult<TargetYieldOutput> result = targetYieldConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response delete(@RequestParam(value = "yieldId") String yieldId) {
        targetYieldService.delete(yieldId);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "审核")
    @PostMapping(value = "audit")
    public Response audit(@RequestParam(value = "yieldId") String yieldId) {
        targetYieldService.audit(yieldId);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "反审核")
    @PostMapping(value = "cancelAudit")
    public Response cancelAudit(@RequestParam(value = "yieldId") String yieldId) {
        targetYieldService.cancelAudit(yieldId);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "详情")
    @PostMapping(value = "detail")
    public Response<TargetYieldOutput> detail(@RequestParam("machineTypeId") String machineTypeId,
                                              @RequestParam("shift") String shift,
                                              @RequestParam("attendanceDate") LocalDate attendanceDate) {
        TargetYieldQueryEntity targetYieldQueryEntity = new TargetYieldQueryEntity();
        targetYieldQueryEntity.setShift(shift);
        targetYieldQueryEntity.setMachineTypeId(machineTypeId);
        targetYieldQueryEntity.setAttendanceDate(attendanceDate);
        TargetYieldEntity targetYieldEntity = targetYieldService.detail(targetYieldQueryEntity);
        return Response.ok(targetYieldConverter.entityToOut(targetYieldEntity));
    }

}