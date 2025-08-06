package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ShiftsMarkingEditReq;
import cn.com.pinai.center.bean.api.req.ShiftsMaterialEditReq;
import cn.com.pinai.center.bean.api.req.ShiftsProductEditReq;
import cn.com.pinai.center.bean.entity.ShiftsEntity;
import cn.com.pinai.center.converter.ShiftsConverter;
import cn.com.pinai.center.service.ShiftsService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/center/shifts")
@Api(tags = "排班功能")
public class ShiftsController {

    @Resource
    private ShiftsConverter shiftsConverter;
    @Resource
    private ShiftsService shiftsService;

    @ApiOperation(value = "获取指定月的排班信息")
    @PostMapping(value = "initShifts")
    @LogAnnotation
    public Response<List<Map<String, Object>>> initShifts(@RequestParam("year") int year, @RequestParam("month") int month) {
        return Response.ok(shiftsService.initShifts(year, month));
    }

    @ApiOperation(value = "修改喷码排班信息")
    @PostMapping(value = "editMarking")
    public Response<Boolean> editMarking(@RequestBody @Validated ShiftsMarkingEditReq req) {
        return Response.ok(shiftsService.editMarking(req));
    }

    @ApiOperation(value = "修改生产排班信息")
    @PostMapping(value = "editProduct")
    public Response<Boolean> editProduct(@RequestBody @Validated ShiftsProductEditReq req) {
        return Response.ok(shiftsService.editProduct(req));
    }

    @ApiOperation(value = "获取物料信息")
    @PostMapping(value = "getMaterialCodes")
    public Response<List<String>> getMaterialCodes(@RequestBody @Validated ShiftsMaterialEditReq req) {
        ShiftsEntity entity = shiftsConverter.shiftsMaterialEditReqToEntity(req);
        // 获取生产排班
        entity.setShiftCategory("product");
        return Response.ok(shiftsService.getMaterialCodes(entity));
    }
}
