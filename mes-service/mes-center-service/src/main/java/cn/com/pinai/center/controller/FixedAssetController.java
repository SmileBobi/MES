package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.FixedAssetAddReq;
import cn.com.pinai.center.bean.api.req.FixedAssetEditReq;
import cn.com.pinai.center.bean.api.req.FixedAssetPageQueryReq;
import cn.com.pinai.center.bean.api.resp.FixedAssetOutput;
import cn.com.pinai.center.bean.entity.FixedAssetEntity;
import cn.com.pinai.center.bean.entity.FixedAssetQueryEntity;
import cn.com.pinai.center.converter.FixedAssetConverter;
import cn.com.pinai.center.service.FixedAssetService;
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

/**
* <p>
* 固定资产表 前端控制器
* </p>
*
* @author pinai
* @since 2023-12-26 16:19:01
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/fixedAsset")
// TODO:定义API
@Api(tags = "固定资产卡片")
public class FixedAssetController {

    @Resource
    private FixedAssetService fixedAssetService;
    @Resource
    private FixedAssetConverter fixedAssetConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated FixedAssetAddReq fixedAssetAddReq) {
        FixedAssetEntity fixedAssetEntity = fixedAssetConverter.fixedAssetDOAddToEntity
(fixedAssetAddReq);
        fixedAssetService.add(fixedAssetEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated FixedAssetEditReq fixedAssetEditReq) {
        FixedAssetEntity fixedAssetEntity = fixedAssetConverter.fixedAssetDOEditToEntity(fixedAssetEditReq);
        fixedAssetService.edit(fixedAssetEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<FixedAssetOutput>> pageQuery(@RequestBody @Validated FixedAssetPageQueryReq
fixedAssetPageQueryReq) {
        FixedAssetQueryEntity fixedAssetQueryEntity = fixedAssetConverter.fixedAssetDOQueryToEntity(fixedAssetPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(fixedAssetPageQueryReq.getPageIndex(), fixedAssetPageQueryReq.getPageSize());
        PageResult<FixedAssetEntity> pageResult = fixedAssetService.pageQuery(fixedAssetQueryEntity,
pageQueryEntity);
        PageResult<FixedAssetOutput> result = fixedAssetConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

}