
package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ExamUserScorePageQueryReq;
import cn.com.pinai.center.bean.api.resp.ExamUserScoreOutInfo;
import cn.com.pinai.center.bean.entity.ExamPaperUserPreviewEntity;
import cn.com.pinai.center.bean.entity.ExamUserScoreEntity;
import cn.com.pinai.center.bean.entity.ExamUserScoreQueryEntity;
import cn.com.pinai.center.converter.ExamUserScoreConverter;
import cn.com.pinai.center.service.ExamUserScoreService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 员工成绩控制器
 */

@RestController
@RequestMapping(value = "/center/examUserScore")
@Api(tags = "员工成绩列表功能")
public class ExamUserScoreController {

    @Resource
    private ExamUserScoreConverter converter;
    @Resource
    private ExamUserScoreService service;

    @ApiOperation(value = "查看试卷")
    @PostMapping(value = "viewPaper")
    @LogAnnotation
    public Response<ExamPaperUserPreviewEntity> viewPaper(@ApiParam(value = "用户ID", required = true) @RequestParam(value = "userId") String userId,
                                                          @ApiParam(value = "试卷ID", required = true) @RequestParam(value = "paperId") String paperId) {
        return Response.ok(service.viewPaper(userId, paperId));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<ExamUserScoreOutInfo>> pageQuery(@RequestBody ExamUserScorePageQueryReq queryReq) {
        ExamUserScoreQueryEntity examUserScoreQueryEntity = converter.queryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<ExamUserScoreEntity> pageResult = service.pageQuery(examUserScoreQueryEntity, pageQueryEntity);
        PageResult<ExamUserScoreOutInfo> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}
