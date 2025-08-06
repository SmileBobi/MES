package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.CodeRepaintFeign;
import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.CodeRepaintOutInfo;
import cn.com.pinai.center.bean.entity.CodeRepaintDelEntity;
import cn.com.pinai.center.bean.entity.CodeRepaintEntity;
import cn.com.pinai.center.bean.entity.CodeRepaintQueryEntity;
import cn.com.pinai.center.converter.CodeRepaintConverter;
import cn.com.pinai.center.service.CodeRepaintService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportCodeRepaint;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.feign.ExcelImportCodeRepaintFeign;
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
* 序列号重绘表 前端控制器
* </p>
*
* @author pinai
* @since 2022-09-14 14:42:55
*/
@RestController
@RequestMapping("/center/codeRepaint")
@Api(tags = "喷码重绘")
public class CodeRepaintController implements ExcelImportCodeRepaintFeign, CodeRepaintFeign {

    @Resource
    private CodeRepaintService codeRepaintService;
    @Resource
    private CodeRepaintConverter codeRepaintConverter;

    @Override
    public Response importSingleData(ExcelImportCodeRepaint data) {
        CodeRepaintEntity codeRepaint = codeRepaintConverter.excelImportDataToEntity(data);
        return codeRepaintService.importSingleData(codeRepaint);
    }

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated CodeRepaintAddReq codeRepaintAddReq) {
        CodeRepaintEntity codeRepaintEntity = codeRepaintConverter.codeRepaintDOAddToEntity(codeRepaintAddReq);
        codeRepaintService.add(codeRepaintEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated CodeRepaintEditReq codeRepaintEditReq) {
        CodeRepaintEntity codeRepaintEntity = codeRepaintConverter.codeRepaintDOEditToEntity(codeRepaintEditReq);
        codeRepaintService.edit(codeRepaintEntity);
        return Response.OK_VOID;
    }

    @Override
    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<CodeRepaintOutInfo>> pageQuery(@RequestBody @Validated CodeRepaintPageQueryReq codeRepaintPageQueryReq) {
            CodeRepaintQueryEntity codeRepaintQueryEntity = codeRepaintConverter.codeRepaintDOQueryToEntity(codeRepaintPageQueryReq);
            PageQueryEntity pageQueryEntity = new PageQueryEntity(codeRepaintPageQueryReq.getPageIndex(), codeRepaintPageQueryReq.getPageSize());
            PageResult<CodeRepaintEntity> pageResult = codeRepaintService.pageQuery(codeRepaintQueryEntity, pageQueryEntity);
            PageResult<CodeRepaintOutInfo> result = codeRepaintConverter.pageEntityToPageOut(pageResult);
            return Response.ok(result);
        }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<HandleResultOutInfo> delete(@RequestBody @Validated CodeRepaintDeleteReq codeRepaintDeleteReq) {
        CodeRepaintDelEntity codeRepaintEntity = codeRepaintConverter.codeRepaintDelReqToEntity(codeRepaintDeleteReq);
        return codeRepaintService.delete(codeRepaintEntity);
    }

    @ApiOperation("喷码重绘")
    @PostMapping(value = "repaint")
    @LogAnnotation
    public Response repaint(@RequestBody @Validated CodeRepaintReq codeRepaintReq){
        codeRepaintService.repaint(codeRepaintReq);
        return Response.OK_VOID;
    }

    @ApiOperation("喷码重绘物料校验")
    @PostMapping(value = "repaintCheck")
    public Response repaintCheck(@RequestBody @Validated CodeRepaintCheckReq codeRepaintCheckReq){
        return codeRepaintService.repaintCheck(codeRepaintCheckReq);
    }

    @Override
    @ApiOperation(value = "喷码重绘列表导出")
    public Response<List<CodeRepaintOutInfo>> queryList(CodeRepaintPageQueryReq req) {
        CodeRepaintQueryEntity entity = codeRepaintConverter.codeRepaintDOQueryToEntity(req);
        List<CodeRepaintEntity> pageResult = codeRepaintService.listQuery(entity);
        List<CodeRepaintOutInfo> result = codeRepaintConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }
}