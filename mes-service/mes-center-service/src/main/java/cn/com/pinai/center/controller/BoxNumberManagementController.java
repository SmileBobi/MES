package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.BoxNumberManagementAddReq;
import cn.com.pinai.center.bean.api.req.BoxNumberManagementEditReq;
import cn.com.pinai.center.bean.api.req.BoxNumberManagementPageQueryReq;
import cn.com.pinai.center.bean.api.req.BoxNumberManagementUnbindReq;
import cn.com.pinai.center.bean.api.resp.BoxNumberManagementOutInfo;
import cn.com.pinai.center.bean.api.resp.PackageRecordsOutput;
import cn.com.pinai.center.bean.api.resp.WorkProcedureOutput;
import cn.com.pinai.center.bean.entity.BoxNumberManagementEntity;
import cn.com.pinai.center.bean.entity.BoxNumberManagementUnbindEntity;
import cn.com.pinai.center.bean.entity.PackageRecordsEntity;
import cn.com.pinai.center.converter.BoxNumberManagementConverter;
import cn.com.pinai.center.service.BoxNumberManagementService;
import cn.com.pinai.center.service.PackageRecordsService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.BoxNumberStatusEnum;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping(value = "/center/boxNumberManagement")
@Api(tags = "箱号管理功能")
public class BoxNumberManagementController {

    @Resource
    private BoxNumberManagementConverter boxNumberManagementConverter;
    @Resource
    private BoxNumberManagementService boxNumberManagementService;
    @Resource
    private PackageRecordsService packageRecordsService;

    @ApiOperation(value = "新增箱号管理记录")
    @PostMapping(value = "add")
    public Response add(@RequestBody BoxNumberManagementAddReq addReq) {
        BoxNumberManagementEntity customMaterialComparisonEntity = boxNumberManagementConverter.addToEntity(addReq);
        // 状态默认标准
        customMaterialComparisonEntity.setStatus(BoxNumberStatusEnum.STANDARD.getStatus());
        customMaterialComparisonEntity.setDaysAllowed(1);
        boxNumberManagementService.add(customMaterialComparisonEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑箱号管理记录")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody BoxNumberManagementEditReq editReq) {
        BoxNumberManagementEntity customMaterialComparisonEntity = boxNumberManagementConverter.editToEntity(editReq);
        customMaterialComparisonEntity.setUpdateTime(new Date());
        boxNumberManagementService.edit(customMaterialComparisonEntity);
        packageRecordsService.editRecordsStatus(customMaterialComparisonEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "更新箱号存放日期")
    @PostMapping(value = "updateBoxAllowedDate")
    public Response updateBoxAllowedDate(@RequestBody BoxNumberManagementEditReq editReq) {
        BoxNumberManagementEntity boxNumberManagementEntity = boxNumberManagementConverter.editToEntity(editReq);
        boxNumberManagementEntity.setUpdateTime(new Date());
        boxNumberManagementService.updateBoxAllowedDate(boxNumberManagementEntity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<BoxNumberManagementOutInfo>> pageQuery(@RequestBody BoxNumberManagementPageQueryReq pageQueryReq) {
        return Response.ok(boxNumberManagementService.boxNumberManagementQuery(pageQueryReq));
    }

    @ApiOperation(value = "解绑箱号")
    @PostMapping(value = "unbind")
    @LogAnnotation
    public Response unbind(@RequestBody BoxNumberManagementUnbindReq editReq) {
        BoxNumberManagementUnbindEntity unbindEntity = boxNumberManagementConverter.unbindReqToEntity(editReq);
        return boxNumberManagementService.unbind(unbindEntity);
    }


    @ApiOperation(value = "获取箱号绑定工序")
    @PostMapping(value = "getWorkProcedure")
    public Response<List<WorkProcedureOutput>> getWorkProcedure(@RequestParam("boxNumber") String boxNumber) {
        return Response.ok(boxNumberManagementService.getWorkProcedure(boxNumber));
    }

    @ApiOperation(value = "解除锁定")
    @PostMapping(value = "unLock")
    public Response unLock(@RequestParam("boxNumber") String boxNumber) {
        return Response.ok(boxNumberManagementService.unLock(boxNumber));
    }

    @ApiOperation(value = "根据箱号查询箱子信息")
    @PostMapping(value = "getOneByPackageCode")
    public Response<BoxNumberManagementEntity> getOneByPackageCode(@RequestParam("packageCode") String packageCode) {
        BoxNumberManagementEntity entity = boxNumberManagementService.getOneByPackageCode(packageCode);
        return Response.ok(entity);
    }
}
