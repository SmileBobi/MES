package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.PunchShapeFeign;
import cn.com.pinai.center.bean.api.req.PunchShapeAddReq;
import cn.com.pinai.center.bean.api.req.PunchShapePageQueryReq;
import cn.com.pinai.center.bean.api.resp.PunchShapeOutput;
import cn.com.pinai.center.bean.entity.PunchShapeEntity;
import cn.com.pinai.center.bean.entity.PunchShapeQueryEntity;
import cn.com.pinai.center.converter.PunchShapeConverter;
import cn.com.pinai.center.service.PunchShapeService;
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

@RestController
@RequestMapping(value = "/center/punchShape")
@Api(tags = "冲外形列表功能")
public class PunchShapeController implements PunchShapeFeign {

    @Resource
    private PunchShapeConverter converter;
    @Resource
    private PunchShapeService service;

    @ApiOperation(value = "贴膜周转标签验证")
    @PostMapping(value = "checkOsp")
    @LogAnnotation
    public Response checkOsp(@RequestBody @Validated PunchShapeAddReq req) {
        return Response.ok(service.checkOsp(req));
    }

    @ApiOperation(value = "生产报工")
    @PostMapping(value = "report")
    @LogAnnotation
    public Response report(@RequestBody @Validated PunchShapeAddReq req) {
        return Response.ok(service.report(req));
    }

    @Override
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<PunchShapeOutput>> pageQuery(@RequestBody PunchShapePageQueryReq pageQueryReq) {
        PunchShapeQueryEntity queryEntity = converter.queryToEntity(pageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(pageQueryReq.getPageIndex(), pageQueryReq.getPageSize());
        PageResult<PunchShapeEntity> pageResult = service.pageQuery(queryEntity, pageQueryEntity);
        PageResult<PunchShapeOutput> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "冲外形列表导出")
    public Response<List<PunchShapeOutput>> queryList(PunchShapePageQueryReq pageQueryReq) {
        PunchShapeQueryEntity PunchShapeQueryEntity = converter.queryToEntity(pageQueryReq);
        List<PunchShapeEntity> pageResult = service.listQuery(PunchShapeQueryEntity);
        List<PunchShapeOutput> result = converter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

}
