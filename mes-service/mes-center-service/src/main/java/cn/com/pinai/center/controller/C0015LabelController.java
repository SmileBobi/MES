package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.C0001LabelAddReq;
import cn.com.pinai.center.bean.api.req.C0015LabelAddReq;
import cn.com.pinai.center.bean.api.req.C0015LabelQueryReq;
import cn.com.pinai.center.bean.api.resp.C0001LabelOutInfo;
import cn.com.pinai.center.bean.api.resp.C0015LabelOutInfo;
import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0015LabelEntity;
import cn.com.pinai.center.bean.entity.C0015LabelQueryEntity;
import cn.com.pinai.center.converter.C0015LabelConverter;
import cn.com.pinai.center.service.C0015LabelService;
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
@RequestMapping(value = "/center/C0015Label")
@Slf4j
@Api(tags = "C0015标签")
public class C0015LabelController {

    @Resource
    private C0015LabelService c0015LabelService;
    @Resource
    private C0015LabelConverter c0015LabelConverter;


    @LogAnnotation
    @ApiOperation(value = "打印")
    @PostMapping(value = "print")
    public Response<List<String>> add(@Validated @RequestBody C0015LabelAddReq req) {
        C0015LabelEntity entity = c0015LabelConverter.addReqToC0015LabelEntity(req);
        return Response.ok(c0015LabelService.print(entity,req.getPrintNumber()));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<C0015LabelOutInfo>> pageQuery(@Validated @RequestBody C0015LabelQueryReq req) {
        C0015LabelQueryEntity entity = c0015LabelConverter.queryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<C0015LabelEntity> pageResult = c0015LabelService.pageQuery(entity, pageQueryEntity);
        PageResult<C0015LabelOutInfo> page = c0015LabelConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

}
