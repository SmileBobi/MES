package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.PrWorkProcedureQueryReq;
import cn.com.pinai.center.bean.api.req.SizeControlRuleAddReq;
import cn.com.pinai.center.bean.api.req.SizeControlRuleEditReq;
import cn.com.pinai.center.bean.api.req.SizeControlRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.PrWorkProcedureOutput;
import cn.com.pinai.center.bean.api.resp.SizeControlRuleOutInfo;
import cn.com.pinai.center.bean.entity.PrWorkProcedureQueryEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteEntity;
import cn.com.pinai.center.bean.entity.SizeControlRuleEntity;
import cn.com.pinai.center.bean.entity.SizeControlRuleQueryEntity;
import cn.com.pinai.center.converter.PrWorkProcedureConverter;
import cn.com.pinai.center.converter.SizeControlRuleConverter;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.center.service.ProcessRouteService;
import cn.com.pinai.center.service.SizeControlRuleService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping(value = "/center/sizeControlRule")
@Api(tags = "尺寸管控规则列表功能")
public class SizeControlRuleController {

    @Resource
    private SizeControlRuleConverter sizeControlRuleConverter;
    @Resource
    private SizeControlRuleService sizeControlRuleService;
    @Resource
    private PrWorkProcedureService prWorkProcedureService;
    @Resource
    private PrWorkProcedureConverter prWorkProcedureConverter;
    @Resource
    private ProcessRouteService processRouteService;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody SizeControlRuleAddReq sizeControlRuleAddReq) {
        SizeControlRuleEntity sizeControlRuleEntity = sizeControlRuleConverter.sizeControlRuleAddToEntity(sizeControlRuleAddReq);
        return Response.ok(sizeControlRuleService.add(sizeControlRuleEntity));
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated SizeControlRuleEditReq sizeControlRuleEditReq) {
        SizeControlRuleEntity sizeControlRuleEntity = sizeControlRuleConverter.sizeControlRuleEditToEntity(sizeControlRuleEditReq);
        return Response.ok(sizeControlRuleService.edit(sizeControlRuleEntity));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(sizeControlRuleService.delete(id));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<SizeControlRuleOutInfo>> pageQuery(@RequestBody SizeControlRulePageQueryReq sizeControlRulePageQueryReq) {
        SizeControlRuleQueryEntity SizeControlRuleQueryEntity = sizeControlRuleConverter.sizeControlRuleQueryToEntity(sizeControlRulePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(sizeControlRulePageQueryReq.getPageIndex(), sizeControlRulePageQueryReq.getPageSize());
        PageResult<SizeControlRuleEntity> pageResult = sizeControlRuleService.pageQuery(SizeControlRuleQueryEntity, pageQueryEntity);
        PageResult<SizeControlRuleOutInfo> sizeControlRuleOutInfoPageResult = sizeControlRuleConverter.pageEntityToPageOut(pageResult);
        return Response.ok(sizeControlRuleOutInfoPageResult);
    }

    @ApiOperation(value = "尺寸标准数据源")
    @PostMapping(value = "listByMaterialCodeAndProduceCode")
    public Response listByMaterialCodeAndProduceCode(@RequestParam(value = "materialCode") String materialCode, @RequestParam(value = "produceCode") String produceCode) {
        return Response.ok(sizeControlRuleService.listByMaterialCodeAndProduceCode(materialCode, produceCode));
    }

    @ApiOperation(value = "单个尺寸标准")
    @PostMapping(value = "getOne")
    public Response getOne(@RequestParam(value = "materialCode") String materialCode, @RequestParam(value = "produceCode") String produceCode, @RequestParam(value = "standard") String standard) {
        return Response.ok(sizeControlRuleService.getOne(materialCode, produceCode, standard));
    }

    @ApiOperation(value = "工艺路线工序查询")
    @PostMapping(value = "queryAllProcedure")
    public Response<List<PrWorkProcedureOutput>> queryAllProcedure(@RequestParam(value = "materialCode") String materialCode) {
        ProcessRouteEntity entity = processRouteService.detail(materialCode);
        if (ObjectUtil.isNull(entity)) {
            return Response.ok(null);
        }
        PrWorkProcedureQueryReq prWorkProcedureQueryReq = new PrWorkProcedureQueryReq();
        prWorkProcedureQueryReq.setProcessCode(entity.getCode());
        PrWorkProcedureQueryEntity prWorkProcedureQueryEntity = prWorkProcedureConverter.prWorkProcedureDOQueryToEntity(prWorkProcedureQueryReq);
        return Response.ok(prWorkProcedureService.queryAllByProcessCode(prWorkProcedureQueryEntity));
    }

}
