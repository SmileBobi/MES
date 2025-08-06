
package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ExamPaperSubmitReq;
import cn.com.pinai.center.bean.api.req.ExamQuestionAnswerReq;
import cn.com.pinai.center.bean.api.req.ExamUserPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ExamUserOutInfo;
import cn.com.pinai.center.bean.entity.ExamPaperEntity;
import cn.com.pinai.center.bean.entity.ExamPaperUserEntity;
import cn.com.pinai.center.bean.entity.ExamUserEntity;
import cn.com.pinai.center.bean.entity.ExamUserQueryEntity;
import cn.com.pinai.center.constant.UserExamResponseCode;
import cn.com.pinai.center.converter.ExamUserConverter;
import cn.com.pinai.center.service.ExamPaperService;
import cn.com.pinai.center.service.ExamUserService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ExamPaperStatusEnum;
import cn.com.pinai.core.helper.Assert;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 个人试卷控制器
 */

@RestController
@RequestMapping(value = "/center/userExam")
@Api(tags = "个人试卷列表功能")
public class ExamUserController {

    @Resource
    private ExamUserConverter converter;
    @Resource
    private ExamUserService service;
    @Resource
    private ExamPaperService examPaperService;

    @ApiOperation(value = "开始考试")
    @PostMapping(value = "startExam")
    @LogAnnotation
    public Response<ExamPaperUserEntity> startExam(@ApiParam(value = "用户ID", required = true) @RequestParam(value = "userId") String userId,
                                                   @ApiParam(value = "试卷ID", required = true) @RequestParam(value = "paperId") String paperId) {
        return Response.ok(service.startExam(userId, paperId));
    }

    @ApiOperation(value = "保存答案")
    @PostMapping(value = "saveAnswer")
    @LogAnnotation
    public Response saveAnswer(@RequestBody @Validated ExamQuestionAnswerReq req) {
        ExamPaperEntity paperEntity = examPaperService.getOneByPaperId(req.getPaperId());
        Assert.notNull(paperEntity, UserExamResponseCode.PAPER_NOT_EXIST, req.getPaperId());
        if (paperEntity.getStatus().equals(ExamPaperStatusEnum.ALREADY_COLLECTED.getStatus())) {
            return Response.error(paperEntity.getStatus(), UserExamResponseCode.PAPER_ALREADY_COLLECTED);
        }
        return Response.ok(service.saveAnswerAsync(req));
    }

    @ApiOperation(value = "提交试卷")
    @PostMapping(value = "submitPaper")
    @LogAnnotation
    public Response<Boolean> submitPaper(@RequestBody @Validated ExamPaperSubmitReq req) {
        return Response.ok(service.submitPaper(req));
    }

    @ApiOperation(value = "查看分数")
    @GetMapping(value = "getScore")
    @LogAnnotation
    public Response<Double> getScore(@ApiParam(value = "用户ID", required = true) @RequestParam(value = "userId") String userId,
                                     @ApiParam(value = "试卷ID", required = true) @RequestParam(value = "paperId") String paperId) {
        return Response.ok(service.getScore(userId, paperId));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<ExamUserOutInfo>> pageQuery(@RequestBody ExamUserPageQueryReq queryReq) {
        ExamUserQueryEntity examUserQueryEntity = converter.queryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<ExamUserEntity> pageResult = service.pageQuery(examUserQueryEntity, pageQueryEntity);
        PageResult<ExamUserOutInfo> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}
