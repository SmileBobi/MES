package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.TcoGaugeMachineFeign;
import cn.com.pinai.center.bean.api.req.TcoGaugeMachineAddReq;
import cn.com.pinai.center.bean.api.req.TcoGaugeMachinePageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoGaugeMachineOutInfo;
import cn.com.pinai.center.bean.entity.TcoGaugeMachineEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeMachineQueryEntity;
import cn.com.pinai.center.converter.TcoGaugeMachineConverter;
import cn.com.pinai.center.service.TcoGaugeMachineService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportTcoGaugeMachine;
import cn.com.pinai.user.feign.ExcelImportTcoGaugeMachineFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author ljz
 * @description TCO治具与机种关联控制器
 * @date 2024/11/18
 */
@RestController
@RequestMapping(value = "/center/tcoGaugeMachine")
@Api(tags = "TCO治具与机种关联列表功能")
public class TcoGaugeMachineController implements TcoGaugeMachineFeign, ExcelImportTcoGaugeMachineFeign {
    @Resource
    private TcoGaugeMachineConverter converter;
    @Resource
    private TcoGaugeMachineService service;

    @Override
    public Response importSingleData(ExcelImportTcoGaugeMachine data) {
        return service.importSave(data);
    }

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response<Boolean> add(@RequestBody @Validated TcoGaugeMachineAddReq req) {
        TcoGaugeMachineEntity entity = converter.reqToEntity(req);
        return Response.ok(service.add(entity));
    }

    @ApiOperation(value = "修改")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response<Boolean> edit(@RequestBody @Validated TcoGaugeMachineAddReq req) {
        TcoGaugeMachineEntity entity = converter.reqToEntity(req);
        return Response.ok(service.edit(entity));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(service.delete(id));
    }

    @Override
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<TcoGaugeMachineOutInfo>> pageQuery(@RequestBody TcoGaugeMachinePageQueryReq queryReq) {
        TcoGaugeMachineQueryEntity queryEntity = converter.queryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<TcoGaugeMachineEntity> pageResult = service.pageQuery(queryEntity, pageQueryEntity);
        PageResult<TcoGaugeMachineOutInfo> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    public Response<List<TcoGaugeMachineOutInfo>> queryList(TcoGaugeMachinePageQueryReq queryReq) {
        TcoGaugeMachineQueryEntity queryEntity = converter.queryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<TcoGaugeMachineEntity> pageResult = service.pageQuery(queryEntity, pageQueryEntity);
        List<TcoGaugeMachineEntity> data = pageResult.getData();
        return Response.ok(converter.entitiesToOutList(data));
    }

    @ApiOperation(value = "根据治具编码获取")
    @GetMapping(value = "listByGaugeCode")
    @LogAnnotation
    public Response<List<TcoGaugeMachineEntity>> listByGaugeCode(@RequestParam(value = "gaugeCode") String gaugeCode) {
        return Response.ok(service.listByGaugeCode(gaugeCode));
    }
}
