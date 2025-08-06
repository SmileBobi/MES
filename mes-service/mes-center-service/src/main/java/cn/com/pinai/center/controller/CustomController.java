package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.CustomAddReq;
import cn.com.pinai.center.bean.api.req.CustomEditReq;
import cn.com.pinai.center.bean.api.req.CustomPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CustomOutInfo;
import cn.com.pinai.center.bean.entity.CustomEntity;
import cn.com.pinai.center.bean.entity.CustomImportEntity;
import cn.com.pinai.center.bean.entity.CustomQueryEntity;
import cn.com.pinai.center.converter.CustomConverter;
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
@RequestMapping(value = "/center/custom")
@Api(tags = "客户列表功能")
public class CustomController implements ExcelImportCustomFeign {

    @Resource
    private CustomConverter customConverter;
    @Resource
    private CustomService customService;

    @Override
    public Response importSingleData(ExcelImportCustom data) {
        CustomImportEntity entity = customConverter.importDataToEntity(data);
        return customService.importSave(entity);
    }

    @ApiOperation(value = "新增客户记录")
    @PostMapping(value = "add")
    public Response add(@RequestBody CustomAddReq customAddReq) {
        CustomEntity customEntity = customConverter.customAddToEntity(customAddReq);
        customEntity.setStatus(ReviewStatusEnum.FAIL.getStatus());
        customService.add(customEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated CustomEditReq customEditReq) {
        CustomEntity customEntity = customConverter.customEditToEntity(customEditReq);
        customService.edit(customEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除客户记录")
    @PostMapping(value = "delete")
    public Response delete(@RequestParam(value = "code") String code) {
        customService.delete(code);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<CustomOutInfo>> pageQuery(@RequestBody CustomPageQueryReq customPageQueryReq) {
        CustomQueryEntity customQueryEntity = customConverter.customQueryToEntity(customPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(customPageQueryReq.getPageIndex(), customPageQueryReq.getPageSize());
        PageResult<CustomEntity> pageResult = customService.pageQuery(customQueryEntity, pageQueryEntity);
        PageResult<CustomOutInfo> customOutInfoPageResult = customConverter.pageEntityToPageOut(pageResult);
        return Response.ok(customOutInfoPageResult);
    }

    @ApiOperation(value = "审核")
    @PostMapping(value = "audit")
    public Response audit(@RequestParam(value = "code") String code) {
        customService.audit(code);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "反审核")
    @PostMapping(value = "cancelAudit")
    public Response cancelAudit(@RequestParam(value = "code") String code) {
        customService.cancelAudit(code);
        return Response.OK_VOID;
    }

    @GetMapping(value = "queryAllCustomids")
    @ApiOperation(value = "查询所有客户")
    public Response<List<CustomOutInfo>> queryAll() {
        return Response.ok(customService.customQueryAll());
    }
}
