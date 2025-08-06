package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.InspectNormsAddReq;
import cn.com.pinai.center.bean.api.req.InspectNormsEditReq;
import cn.com.pinai.center.bean.api.req.InspectNormsPageQueryReq;
import cn.com.pinai.center.bean.api.req.InspectNormsQueryReq;
import cn.com.pinai.center.bean.api.resp.InspectNormsOutput;
import cn.com.pinai.center.bean.entity.InspectNormsEntity;
import cn.com.pinai.center.bean.entity.InspectNormsQueryEntity;
import cn.com.pinai.center.converter.InspectNormsConverter;
import cn.com.pinai.center.service.InspectNormsService;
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
* <p>
* 检验规格 前端控制器
* </p>
*
* @author pinai
* @since 2024-05-21 15:34:44
*/
@RestController
@RequestMapping("/center/inspectNorms")
@Api(tags = "校验规格管理")
public class InspectNormsController {

    @Resource
    private InspectNormsService inspectNormsService;
    @Resource
    private InspectNormsConverter inspectNormsConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated InspectNormsAddReq inspectNormsAddReq) {
        InspectNormsEntity inspectNormsEntity = inspectNormsConverter.inspectNormsDOAddToEntity(inspectNormsAddReq);
        inspectNormsService.add(inspectNormsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated InspectNormsEditReq inspectNormsEditReq) {
        InspectNormsEntity inspectNormsEntity = inspectNormsConverter.inspectNormsDOEditToEntity(inspectNormsEditReq);
        inspectNormsService.edit(inspectNormsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response delete(@RequestParam(value = "id") Long id) {
        inspectNormsService.deleteById(id);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<InspectNormsOutput>> pageQuery(@RequestBody @Validated InspectNormsPageQueryReq inspectNormsPageQueryReq) {
        InspectNormsQueryEntity inspectNormsQueryEntity = inspectNormsConverter.inspectNormsDOQueryToEntity(inspectNormsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(inspectNormsPageQueryReq.getPageIndex(), inspectNormsPageQueryReq.getPageSize());
        PageResult<InspectNormsEntity> pageResult = inspectNormsService.pageQuery(inspectNormsQueryEntity,pageQueryEntity);
        PageResult<InspectNormsOutput> result = inspectNormsConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @PostMapping(value = "getNorms")
    @ApiOperation(value = "规格查询")
    public Response<List<InspectNormsOutput>> getNorms(@RequestBody @Validated InspectNormsQueryReq inspectNormsQueryReq) {
        return Response.ok(inspectNormsService.getNorms(inspectNormsQueryReq));
    }
}