package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.TcoResistanceAddReq;
import cn.com.pinai.center.bean.api.req.TcoResistanceEditReq;
import cn.com.pinai.center.bean.api.req.TcoResistancePageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoResistanceOutInfo;
import cn.com.pinai.center.bean.entity.TcoResistanceEntity;
import cn.com.pinai.center.bean.entity.TcoResistanceQueryEntity;
import cn.com.pinai.center.converter.TcoResistanceConverter;
import cn.com.pinai.center.service.TcoResistanceService;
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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author ljz
 * @description TCO电测阻值规则控制器
 * @date 2024/11/04
 */
@RestController
@RequestMapping(value = "/center/tcoResistance")
@Api(tags = "TCO电测阻值规则列表功能")
public class TcoResistanceController {
    @Resource
    private TcoResistanceConverter converter;
    @Resource
    private TcoResistanceService service;
    @Resource
    private BatchHelper batchHelper;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response<Boolean> add(@RequestBody @Validated TcoResistanceAddReq req) {
        TcoResistanceEntity entity = converter.addToEntity(req);
        return Response.ok(service.add(entity));
    }

    @ApiOperation(value = "修改")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response<Boolean> edit(@RequestBody @Validated TcoResistanceEditReq req) {
        TcoResistanceEntity entity = converter.editToEntity(req);
        return Response.ok(service.edit(entity));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(service.delete(id));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<TcoResistanceOutInfo>> pageQuery(@RequestBody TcoResistancePageQueryReq queryReq) {
        TcoResistanceQueryEntity queryEntity = converter.queryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<TcoResistanceEntity> pageResult = service.pageQuery(queryEntity, pageQueryEntity);
        PageResult<TcoResistanceOutInfo> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "根据机种获取已审核的规则")
    @GetMapping(value = "getByMachineTypeName")
    @LogAnnotation
    public Response<TcoResistanceOutInfo> getByMachineTypeName(@RequestParam(value = "machineTypeName") String machineTypeName) {
        TcoResistanceEntity entity = service.getByMachineTypeName(machineTypeName);
        return Response.ok(converter.entityToOut(entity));
    }

    @PostMapping(value = "batchHandle")
    @LogAnnotation
    @ApiOperation(value = "批量审核处理")
    public Response batchHandle(@RequestBody @Validated BatchRequest req) {
        BatchEntity batchEntity = converter.batchToEntity(req);
        BatchHandleEntity handleEntity = batchHelper.handler(BatchTypeEnum.TCO_RESISTANCE.getType(), batchEntity);
        return Response.ok(handleEntity);
    }
}
