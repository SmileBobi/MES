package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.InspectItemAddReq;
import cn.com.pinai.center.bean.api.req.InspectItemEditReq;
import cn.com.pinai.center.bean.api.req.InspectItemPageQueryReq;
import cn.com.pinai.center.bean.api.resp.InspectItemOutput;
import cn.com.pinai.center.bean.entity.InspectItemEntity;
import cn.com.pinai.center.bean.entity.InspectItemQueryEntity;
import cn.com.pinai.center.converter.InspectItemConverter;
import cn.com.pinai.center.service.InspectItemService;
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
* 检验项 前端控制器
* </p>
*
* @author pinai
* @since 2024-05-17 08:53:54
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/inspectItem")
// TODO:定义API
@Api(tags = "校验项管理")
public class InspectItemController {

    @Resource
    private InspectItemService inspectItemService;
    @Resource
    private InspectItemConverter inspectItemConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated InspectItemAddReq inspectItemAddReq) {
        InspectItemEntity inspectItemEntity = inspectItemConverter.inspectItemDOAddToEntity
(inspectItemAddReq);
        inspectItemService.add(inspectItemEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated InspectItemEditReq inspectItemEditReq) {
        InspectItemEntity inspectItemEntity = inspectItemConverter.inspectItemDOEditToEntity(inspectItemEditReq);
        inspectItemService.edit(inspectItemEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<InspectItemOutput>> pageQuery(@RequestBody @Validated InspectItemPageQueryReq
inspectItemPageQueryReq) {
        InspectItemQueryEntity inspectItemQueryEntity = inspectItemConverter.inspectItemDOQueryToEntity(inspectItemPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(inspectItemPageQueryReq.getPageIndex(), inspectItemPageQueryReq.getPageSize());
        PageResult<InspectItemEntity> pageResult = inspectItemService.pageQuery(inspectItemQueryEntity,
pageQueryEntity);
        PageResult<InspectItemOutput> result = inspectItemConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

    @ApiOperation(value = "查找所有校验项")
    @GetMapping(value = "getAllInspectItem")
    public Response<List<InspectItemOutput>> getAllInspectItem() {
        List<InspectItemOutput> items = inspectItemService.getAllInspectItem();
        return Response.ok(items);
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> edit(@RequestParam("id") Long id) {
        return Response.ok(inspectItemService.deleteById(id));
    }
}