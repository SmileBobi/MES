package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.MachineTypeAddTypeReq;
import cn.com.pinai.center.bean.api.req.MachineTypeEditReq;
import cn.com.pinai.center.bean.api.req.MachineTypeQueryReq;
import cn.com.pinai.center.bean.api.resp.MachineTypeOutInfo;
import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MachineTypeQueryEntity;
import cn.com.pinai.center.converter.MachineTypeConverter;
import cn.com.pinai.center.service.MachineTypeServiceI;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.req.BatchRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.BatchHelper;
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
@RequestMapping(value = "machineType")
@Slf4j
@Api(tags = "机种管理")
public class MachineTypeController {

    @Autowired
    private MachineTypeServiceI machineTypeServiceI;

    @Resource
    private MachineTypeConverter machineTypeConverter;

    @Resource
    private BatchHelper batchHelper;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response add(@Validated @RequestBody MachineTypeAddTypeReq req) {
        MachineTypeEntity typeEntity = machineTypeConverter.addReqToMachineType(req);
        machineTypeServiceI.add(typeEntity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    @ApiOperation(value = "修改")
    public Response edit(@Validated @RequestBody MachineTypeEditReq req) {
        MachineTypeEntity entity = machineTypeConverter.editReqToMachineType(req);
        machineTypeServiceI.edit(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response delete(@RequestParam("machineTypeId") String machineTypeId) {
        machineTypeServiceI.delete(machineTypeId);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页")
    public Response<PageResult<MachineTypeOutInfo>> pageQuery(@Validated @RequestBody MachineTypeQueryReq req) {
        MachineTypeQueryEntity entity = machineTypeConverter.queryToMachineTypeEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<MachineTypeEntity> pageResult = machineTypeServiceI.pageQuery(entity, pageQueryEntity);
        PageResult<MachineTypeOutInfo> page = machineTypeConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @GetMapping("allMachineType")
    @ApiOperation(value = "所有的机种类型")
    public Response<List<MachineTypeOutInfo>> allMachineType() {
        List<MachineTypeEntity> entities = machineTypeServiceI.allMachineType();
        return Response.ok(machineTypeConverter.entitiesToOutList(entities));
    }

    @PostMapping(value = "batchHandle")
    @LogAnnotation
    @ApiOperation(value = "批量审核处理")
    public Response batchHandle(@RequestBody @Validated BatchRequest req) {
        BatchEntity batchEntity = machineTypeConverter.batchToEntity(req);
        BatchHandleEntity handleEntity = batchHelper.handler(BatchTypeEnum.MACHINE_TYPE.getType(), batchEntity);
        return Response.ok(handleEntity);
    }

    @GetMapping("listAvailable")
    @ApiOperation(value = "所有已审核的机种")
    public Response<List<MachineTypeOutInfo>> listAvailable() {
        List<MachineTypeEntity> entities = machineTypeServiceI.listAvailable();
        return Response.ok(machineTypeConverter.entitiesToOutList(entities));
    }

}
