package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.CustomLabelCodeRuleOutInfo;
import cn.com.pinai.center.bean.api.resp.CustomOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.CustomConverter;
import cn.com.pinai.center.converter.CustomLabelCodeRuleConverter;
import cn.com.pinai.center.service.CustomLabelCodeRuleService;
import cn.com.pinai.center.service.CustomService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.user.api.excel.ExcelImportCustom;
import cn.com.pinai.user.feign.ExcelImportCustomFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping(value = "/center/customLabelCodeRule")
@Api(tags = "客户标签编码规则功能")
public class CustomLabelCodeRuleController {

    @Resource
    private CustomLabelCodeRuleConverter customLabelCodeRuleConverter;
    @Resource
    private CustomLabelCodeRuleService customLabelCodeRuleService;

    @ApiOperation(value = "新增客户标签编码规则记录")
    @PostMapping(value = "add")
    public Response add(@RequestBody CustomLabelCodeRuleAddReq customLabelCodeRuleAddReq) {
        CustomLabelCodeRuleEntity customLabelCodeRuleEntity = customLabelCodeRuleConverter.CustomLabelCodeRuleAddToEntity(customLabelCodeRuleAddReq);
        customLabelCodeRuleService.add(customLabelCodeRuleEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated CustomLabelCodeRuleEditReq customLabelCodeRuleEditReq) {
        CustomLabelCodeRuleEntity customLabelCodeRuleEntity = customLabelCodeRuleConverter.CustomLabelCodeRuleEditToEntity(customLabelCodeRuleEditReq);
        customLabelCodeRuleService.edit(customLabelCodeRuleEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除客户记录")
    @PostMapping(value = "delete")
    public Response delete(@RequestParam(value = "customLabelCode") String customLabelCode) {
        customLabelCodeRuleService.delete(customLabelCode);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<CustomLabelCodeRuleOutInfo>> pageQuery(@RequestBody CustomLabelCodeRulePageQueryReq customLabelCodeRulePageQueryReq) {
        CustomLabelCodeRuleQueryEntity customLabelCodeRuleQueryEntity = customLabelCodeRuleConverter.CustomLabelCodeRuleQueryToEntity(customLabelCodeRulePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(customLabelCodeRulePageQueryReq.getPageIndex(), customLabelCodeRulePageQueryReq.getPageSize());
        PageResult<CustomLabelCodeRuleEntity> pageResult = customLabelCodeRuleService.pageQuery(customLabelCodeRuleQueryEntity, pageQueryEntity);
        PageResult<CustomLabelCodeRuleOutInfo> CustomLabelCodeRuleOutInfoPageResult = customLabelCodeRuleConverter.pageEntityToPageOut(pageResult);
        return Response.ok(CustomLabelCodeRuleOutInfoPageResult);
    }

}
