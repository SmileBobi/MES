package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.C0002LabelAddReq;
import cn.com.pinai.center.bean.api.req.C0002LabelQueryReq;
import cn.com.pinai.center.bean.api.resp.C0002LabelOutInfo;
import cn.com.pinai.center.bean.entity.C0002LabelEntity;
import cn.com.pinai.center.bean.entity.C0002LabelQueryEntity;
import cn.com.pinai.center.converter.C0002LabelConverter;
import cn.com.pinai.center.service.C0002LabelService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * C0002标签打印记录
 *
 * @author ljzhong
 */
@RestController
@RequestMapping(value = "/center/C0002Label")
@Slf4j
@Api(tags = "C0002标签打印记录管理")
public class C0002LabelController {

    @Resource
    private C0002LabelService c0002LabelService;
    @Resource
    private C0002LabelConverter c0002LabelConverter;

    @LogAnnotation
    @ApiOperation(value = "打印内箱")
    @PostMapping(value = "printInnerBox")
    public Response printInnerBox(@Validated @RequestBody C0002LabelAddReq req) {
        C0002LabelEntity entity = c0002LabelConverter.addReqToC0002LabelEntity(req);
        c0002LabelService.printInnerBox(entity);
        return Response.OK_VOID;
    }

    @LogAnnotation
    @ApiOperation(value = "打印外箱")
    @PostMapping(value = "printOuterBox")
    public Response<List<C0002LabelEntity>> printOuterBox(@Validated @RequestBody C0002LabelAddReq req) {
        C0002LabelEntity entity = c0002LabelConverter.addReqToC0002LabelEntity(req);
        return Response.ok(c0002LabelService.printOuterBox(entity, req.getPrintNumber()));
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response delete(@RequestParam("id") Long id) {
        c0002LabelService.delete(id);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<C0002LabelOutInfo>> pageQuery(@Validated @RequestBody C0002LabelQueryReq req) {
        C0002LabelQueryEntity entity = c0002LabelConverter.queryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<C0002LabelEntity> pageResult = c0002LabelService.pageQuery(entity, pageQueryEntity);
        PageResult<C0002LabelOutInfo> page = c0002LabelConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }
}
