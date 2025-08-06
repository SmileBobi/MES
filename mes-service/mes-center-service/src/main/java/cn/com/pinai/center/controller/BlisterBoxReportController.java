package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.BlisterBoxReportFeign;
import cn.com.pinai.center.bean.api.req.BlisterBoxReceiveDataReq;
import cn.com.pinai.center.bean.api.req.BlisterBoxReportAddReq;
import cn.com.pinai.center.bean.api.req.BlisterBoxReportEditReq;
import cn.com.pinai.center.bean.api.req.BlisterBoxReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.BlisterBoxReportOutput;
import cn.com.pinai.center.bean.entity.BlisterBoxReportEntity;
import cn.com.pinai.center.bean.entity.BlisterBoxReportQueryEntity;
import cn.com.pinai.center.converter.BlisterBoxReportConverter;
import cn.com.pinai.center.service.BlisterBoxReportService;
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
 * 吸塑盒报工表 前端控制器
 * </p>
 *
 * @author pinai
 * @since 2023-06-20 08:47:25
 */
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/blisterBox")
// TODO:定义API
@Api(tags = "吸塑盒报工管理")
public class BlisterBoxReportController implements BlisterBoxReportFeign {

    @Resource
    private BlisterBoxReportService blisterBoxReportService;

    @Resource
    private BlisterBoxReportConverter blisterBoxReportConverter;


    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated BlisterBoxReportAddReq blisterBoxReportAddReq) {
        BlisterBoxReportEntity blisterBoxReportEntity = blisterBoxReportConverter.blisterBoxReportDOAddToEntity
                (blisterBoxReportAddReq);
        blisterBoxReportService.add(blisterBoxReportEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated BlisterBoxReportEditReq blisterBoxReportEditReq) {
        BlisterBoxReportEntity blisterBoxReportEntity = blisterBoxReportConverter.blisterBoxReportDOEditToEntity(blisterBoxReportEditReq);
        blisterBoxReportService.edit(blisterBoxReportEntity);
        return Response.OK_VOID;
    }

    @Override
    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<BlisterBoxReportOutput>> pageQuery(@RequestBody @Validated BlisterBoxReportPageQueryReq blisterBoxReportPageQueryReq) {
        BlisterBoxReportQueryEntity blisterBoxReportQueryEntity = blisterBoxReportConverter.blisterBoxReportDOQueryToEntity(blisterBoxReportPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(blisterBoxReportPageQueryReq.getPageIndex(), blisterBoxReportPageQueryReq.getPageSize());
        PageResult<BlisterBoxReportEntity> pageResult = blisterBoxReportService.pageQuery(blisterBoxReportQueryEntity,
                pageQueryEntity);
        PageResult<BlisterBoxReportOutput> result = blisterBoxReportConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    public Response<List<BlisterBoxReportOutput>> queryList(BlisterBoxReportPageQueryReq param) {
        BlisterBoxReportQueryEntity blisterBoxReportQueryEntity = blisterBoxReportConverter.blisterBoxReportDOQueryToEntity(param);
        List<BlisterBoxReportEntity> pageResult = blisterBoxReportService.queryList(blisterBoxReportQueryEntity);
        List<BlisterBoxReportOutput> result = blisterBoxReportService.entitiesToOutList(pageResult);
        System.out.println(result.toString());
        return Response.ok(result);
    }

    @ApiOperation(value = "吸塑盒数据传输")
    @PostMapping(value = "receiveData")
    public Response receiveData(@RequestBody @Validated BlisterBoxReceiveDataReq blisterBoxReceiveDataReq) {
        BlisterBoxReportEntity blisterBoxReportEntity = blisterBoxReportConverter.blisterBoxReceiveDOToEntity(blisterBoxReceiveDataReq);
        blisterBoxReportService.add(blisterBoxReportEntity);
        return Response.OK_VOID;
    }
}