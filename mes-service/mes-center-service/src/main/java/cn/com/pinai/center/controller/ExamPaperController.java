
package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ExamPaperAddReq;
import cn.com.pinai.center.bean.api.req.ExamPaperEditReq;
import cn.com.pinai.center.bean.api.req.ExamPaperPageQueryReq;
import cn.com.pinai.center.bean.api.req.ExamPaperPendUserReq;
import cn.com.pinai.center.bean.api.resp.ExamPaperOutInfo;
import cn.com.pinai.center.bean.entity.ExamPaperEntity;
import cn.com.pinai.center.bean.entity.ExamPaperPreviewEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQueryEntity;
import cn.com.pinai.center.converter.ExamPaperConverter;
import cn.com.pinai.center.service.ExamPaperService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷控制器
 */
@RestController
@RequestMapping(value = "/center/examPaper")
@Api(tags = "试卷列表功能")
public class ExamPaperController {

    @Resource
    private ExamPaperConverter converter;
    @Resource
    private ExamPaperService service;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response<Boolean> add(@RequestBody @Validated ExamPaperAddReq req) {
        return Response.ok(service.add(req));
    }

    @ApiOperation(value = "修改")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response<Boolean> edit(@RequestBody @Validated ExamPaperEditReq req) {
        return Response.ok(service.edit(req));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(service.delete(id));
    }

    @ApiOperation(value = "预览试卷")
    @GetMapping(value = "examPaperDetail")
    @LogAnnotation
    public Response<ExamPaperPreviewEntity> examPaperPreview(@ApiParam(value = "试卷ID", required = true) @RequestParam(value = "paperId") String paperId) {
        return Response.ok(service.examPaperPreview(paperId));
    }

    @ApiOperation(value = "更新考试员工ids")
    @PostMapping(value = "savePendingUserIds")
    @LogAnnotation
    public Response savePendingUserIds(@RequestBody @Validated ExamPaperPendUserReq req) {
        return Response.ok(service.savePendingUserIds(req.getPaperId(), req.getUserIds()));
    }

    @ApiOperation(value = "发卷")
    @PostMapping(value = "distributePapers")
    @LogAnnotation
    public Response distributePapers(@ApiParam(value = "试卷ID", required = true) @RequestParam(value = "paperId") String paperId) {
        service.distributePapers(paperId);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "收卷")
    @PostMapping(value = "collectPapers")
    @LogAnnotation
    public Response collectPapers(@ApiParam(value = "试卷ID", required = true) @RequestParam(value = "paperId") String paperId) {
        service.collectPapers(paperId);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "检验试卷是否已收卷")
    @GetMapping(value = "checkPaperCollect")
    @LogAnnotation
    public Response<Boolean> checkPaperCollect(@ApiParam(value = "试卷ID", required = true) @RequestParam(value = "paperId") String paperId) {
        return Response.ok(service.checkPaperCollect(paperId));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<ExamPaperOutInfo>> pageQuery(@RequestBody ExamPaperPageQueryReq queryReq) {
        ExamPaperQueryEntity examPaperQueryEntity = converter.queryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<ExamPaperEntity> pageResult = service.pageQuery(examPaperQueryEntity, pageQueryEntity);
        PageResult<ExamPaperOutInfo> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}
