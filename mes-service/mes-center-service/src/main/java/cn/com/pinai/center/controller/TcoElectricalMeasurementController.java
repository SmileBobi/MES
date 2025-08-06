package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.TcoElectricalMeasurementFeign;
import cn.com.pinai.center.bean.api.req.TcoElectricalMeasurementAddReq;
import cn.com.pinai.center.bean.api.req.TcoElectricalMeasurementPageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoElectricalMeasurementOutInfo;
import cn.com.pinai.center.bean.entity.TcoElectricalMeasurementEntity;
import cn.com.pinai.center.bean.entity.TcoElectricalMeasurementQueryEntity;
import cn.com.pinai.center.converter.TcoElectricalMeasurementConverter;
import cn.com.pinai.center.service.TcoElectricalMeasurementService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @description TCO电测数据控制器
 * @date 2024/11/05
 * @author ljz
 */

@RestController
@RequestMapping(value = "/center/tcoElectricalMeasurement")
@Api(tags = "TCO电测数据列表功能")
public class TcoElectricalMeasurementController implements TcoElectricalMeasurementFeign {
    @Resource
    private TcoElectricalMeasurementConverter converter;
    @Resource
    private TcoElectricalMeasurementService service;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response<Boolean> add(@RequestBody @Validated TcoElectricalMeasurementAddReq req) {
        TcoElectricalMeasurementEntity entity = converter.addToEntity(req);
        return Response.ok(service.add(entity));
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
    public Response<PageResult<TcoElectricalMeasurementOutInfo>> pageQuery(@RequestBody TcoElectricalMeasurementPageQueryReq queryReq) {
        TcoElectricalMeasurementQueryEntity queryEntity = converter.queryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<TcoElectricalMeasurementEntity> pageResult = service.pageQuery(queryEntity, pageQueryEntity);
        PageResult<TcoElectricalMeasurementOutInfo> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    public Response<List<TcoElectricalMeasurementOutInfo>> queryList(TcoElectricalMeasurementPageQueryReq queryReq) {
        TcoElectricalMeasurementQueryEntity queryEntity = converter.queryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<TcoElectricalMeasurementEntity> pageResult = service.pageQuery(queryEntity, pageQueryEntity);
        List<TcoElectricalMeasurementEntity> data = pageResult.getData();
        List<TcoElectricalMeasurementOutInfo> tcoElectricalMeasurementOutInfos = converter.entitiesToOutList(data);
        return Response.ok(tcoElectricalMeasurementOutInfos);
    }

    @ApiOperation(value = "更新B库数据")
    @PostMapping(value = "updateB")
    @LogAnnotation
    public Response updateB() {
        service.updateB();
        return Response.OK_VOID;
    }
}
