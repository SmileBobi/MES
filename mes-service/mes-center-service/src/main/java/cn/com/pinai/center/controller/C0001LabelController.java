package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.C0001LabelAddReq;
import cn.com.pinai.center.bean.api.req.C0001LabelQueryReq;
import cn.com.pinai.center.bean.api.resp.C0001LabelOutInfo;
import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0001LabelQueryEntity;
import cn.com.pinai.center.converter.C0001LabelConverter;
import cn.com.pinai.center.service.C0001LabelService;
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
 * C0001标签打印记录
 *
 * @author ljzhong
 */
@RestController
@RequestMapping(value = "/center/C0001Label")
@Slf4j
@Api(tags = "C0001标签打印记录管理")
public class C0001LabelController {

    @Resource
    private C0001LabelService c0001LabelService;
    @Resource
    private C0001LabelConverter c0001LabelConverter;

    @LogAnnotation
    @ApiOperation(value = "打印")
    @PostMapping(value = "print")
    public Response<List<String>> add(@Validated @RequestBody C0001LabelAddReq req) {
        C0001LabelEntity entity = c0001LabelConverter.addReqToC0001LabelEntity(req);
        return Response.ok(c0001LabelService.print(entity,req.getPrintNumber()));
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response delete(@RequestParam("id") Long id) {
        c0001LabelService.delete(id);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<C0001LabelOutInfo>> pageQuery(@Validated @RequestBody C0001LabelQueryReq req) {
        C0001LabelQueryEntity entity = c0001LabelConverter.queryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<C0001LabelEntity> pageResult = c0001LabelService.pageQuery(entity, pageQueryEntity);
        PageResult<C0001LabelOutInfo> page = c0001LabelConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

}
