package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.OspFeign;
import cn.com.pinai.center.bean.api.req.OspAddReq;
import cn.com.pinai.center.bean.api.req.OspPageQueryReq;
import cn.com.pinai.center.bean.api.resp.OspOutput;
import cn.com.pinai.center.bean.entity.OspEntity;
import cn.com.pinai.center.bean.entity.OspQueryEntity;
import cn.com.pinai.center.converter.OspConverter;
import cn.com.pinai.center.service.OspService;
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
@RequestMapping(value = "/center/osp")
@Api(tags = "OSP列表功能")
public class OspController implements OspFeign {

    @Resource
    private OspConverter converter;
    @Resource
    private OspService service;

    @ApiOperation(value = "贴膜周转标签验证")
    @PostMapping(value = "checkHotPressing")
    @LogAnnotation
    public Response checkHotPressing(@RequestBody @Validated OspAddReq req) {
        return Response.ok(service.checkHotPressing(req));
    }

    @ApiOperation(value = "生产报工")
    @PostMapping(value = "report")
    @LogAnnotation
    public Response report(@RequestBody @Validated OspAddReq req) {
        return Response.ok(service.report(req));
    }

    @Override
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<OspOutput>> pageQuery(@RequestBody OspPageQueryReq pageQueryReq) {
        OspQueryEntity queryEntity = converter.queryToEntity(pageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(pageQueryReq.getPageIndex(), pageQueryReq.getPageSize());
        PageResult<OspEntity> pageResult = service.pageQuery(queryEntity, pageQueryEntity);
        PageResult<OspOutput> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "热压列表导出")
    public Response<List<OspOutput>> queryList(OspPageQueryReq pageQueryReq) {
        OspQueryEntity OspQueryEntity = converter.queryToEntity(pageQueryReq);
        List<OspEntity> pageResult = service.listQuery(OspQueryEntity);
        List<OspOutput> result = converter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

}
