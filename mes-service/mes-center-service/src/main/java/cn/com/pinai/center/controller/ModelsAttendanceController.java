package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.ModelsAttendanceAddReq;
import cn.com.pinai.center.bean.api.req.ModelsAttendanceDetailQueryReq;
import cn.com.pinai.center.bean.api.req.ModelsAttendanceEditReq;
import cn.com.pinai.center.bean.api.req.ModelsAttendancePageQueryReq;
import cn.com.pinai.center.bean.api.resp.ModelsAttendanceOutput;
import cn.com.pinai.center.bean.entity.ModelsAttendanceEntity;
import cn.com.pinai.center.bean.entity.ModelsAttendanceQueryEntity;
import cn.com.pinai.center.converter.ModelsAttendanceConverter;
import cn.com.pinai.center.service.ModelsAttendanceService;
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
 * 机种每日出勤表 前端控制器
 * </p>
 *
 * @author linpl
 * @since 2022-03-08 13:57:52
 */
@RestController
@RequestMapping("/models/attendance")
@Api(tags = "机种每日出勤表")
public class ModelsAttendanceController {

    @Resource
    private ModelsAttendanceService modelsAttendanceService;
    @Resource
    private ModelsAttendanceConverter modelsAttendanceConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated ModelsAttendanceAddReq modelsAttendanceAddReq) {
        ModelsAttendanceEntity modelsAttendanceEntity = modelsAttendanceConverter.modelsAttendanceDOAddToEntity
                (modelsAttendanceAddReq);
        modelsAttendanceService.add(modelsAttendanceEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated ModelsAttendanceEditReq modelsAttendanceEditReq) {
        ModelsAttendanceEntity modelsAttendanceEntity = modelsAttendanceConverter.modelsAttendanceDOEditToEntity(modelsAttendanceEditReq);
        modelsAttendanceService.edit(modelsAttendanceEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response delete(@RequestParam(value = "attendanceId") String attendanceId) {
        modelsAttendanceService.delete(attendanceId);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "审核")
    @PostMapping(value = "audit")
    public Response audit(@RequestParam(value = "attendanceId") String attendanceId) {
        modelsAttendanceService.audit(attendanceId);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "反审核")
    @PostMapping(value = "cancelAudit")
    public Response cancelAudit(@RequestParam(value = "attendanceId") String attendanceId) {
        modelsAttendanceService.cancelAudit(attendanceId);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<ModelsAttendanceOutput>> pageQuery(@RequestBody @Validated ModelsAttendancePageQueryReq
                                                                          modelsAttendancePageQueryReq) {
        ModelsAttendanceQueryEntity modelsAttendanceQueryEntity = modelsAttendanceConverter.modelsAttendanceDOQueryToEntity(modelsAttendancePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(modelsAttendancePageQueryReq.getPageIndex(), modelsAttendancePageQueryReq.getPageSize());
        PageResult<ModelsAttendanceEntity> pageResult = modelsAttendanceService.pageQuery(modelsAttendanceQueryEntity, pageQueryEntity);
        PageResult<ModelsAttendanceOutput> result = modelsAttendanceConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "获取详情信息")
    @PostMapping(value = "detail")
    public Response<ModelsAttendanceOutput> detail(@RequestBody @Validated ModelsAttendanceDetailQueryReq modelsAttendanceDetailQueryReq) {
        ModelsAttendanceQueryEntity modelsAttendanceQueryEntity = modelsAttendanceConverter.modelsAttendanceDetailQueryReqToEntity(modelsAttendanceDetailQueryReq);
        ModelsAttendanceEntity modelsAttendanceEntity = modelsAttendanceService.detail(modelsAttendanceQueryEntity);
        return Response.ok(modelsAttendanceConverter.entityToOut(modelsAttendanceEntity));
    }

}