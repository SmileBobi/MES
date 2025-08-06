package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.WeldReworkFeign;
import cn.com.pinai.center.bean.api.req.WeldReworkPageQueryReq;
import cn.com.pinai.center.bean.api.req.WeldReworkReq;
import cn.com.pinai.center.bean.api.resp.WeldReworkOutput;
import cn.com.pinai.center.bean.entity.WeldReworkEntity;
import cn.com.pinai.center.bean.entity.WeldReworkQueryEntity;
import cn.com.pinai.center.converter.WeldReworkConverter;
import cn.com.pinai.center.service.WeldReworkService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 焊接返工表 前端控制器
 * </p>
 */
@RestController
@RequestMapping("/center/weldRework")
@Api(tags = "焊接返工")
public class WeldReworkController implements WeldReworkFeign {

    @Resource
    private WeldReworkService weldReworkService;
    @Resource
    private WeldReworkConverter weldReworkConverter;

    @ApiOperation(value = "报工")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated WeldReworkReq weldReworkReq) {
        WeldReworkEntity weldReworkEntity = weldReworkConverter.weldReworkReqToScanCodeReportEntity(weldReworkReq);
        weldReworkService.add(weldReworkEntity);
        return Response.OK_VOID;
    }

    @Override
    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<WeldReworkOutput>> pageQuery(@RequestBody @Validated WeldReworkPageQueryReq weldReworkPageQueryReq) {
        WeldReworkQueryEntity weldReworkQueryEntity = weldReworkConverter.weldReworkDOQueryToEntity(weldReworkPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(weldReworkPageQueryReq.getPageIndex(), weldReworkPageQueryReq.getPageSize());
        PageResult<WeldReworkEntity> pageResult = weldReworkService.pageQuery(weldReworkQueryEntity, pageQueryEntity);
        PageResult<WeldReworkOutput> result = weldReworkConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    public Response<List<WeldReworkOutput>> queryList(WeldReworkPageQueryReq weldReworkPageQueryReq) {
        WeldReworkQueryEntity weldReworkQueryEntity = weldReworkConverter.weldReworkDOQueryToEntity(weldReworkPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(weldReworkPageQueryReq.getPageIndex(), weldReworkPageQueryReq.getPageSize());
        List<WeldReworkEntity> pageResult = weldReworkService.queryList(weldReworkQueryEntity, pageQueryEntity);
        List<WeldReworkOutput> result = weldReworkConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

}
