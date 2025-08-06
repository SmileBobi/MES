
package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ExamAnswerPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ExamAnswerOutInfo;
import cn.com.pinai.center.bean.entity.ExamAnswerEntity;
import cn.com.pinai.center.bean.entity.ExamAnswerQueryEntity;
import cn.com.pinai.center.converter.ExamAnswerConverter;
import cn.com.pinai.center.service.ExamAnswerService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 员工答题控制器
 */

@RestController
@RequestMapping(value = "/center/examAnswer")
@Api(tags = "员工答题列表功能")
public class ExamAnswerController {

    @Resource
    private ExamAnswerConverter converter;
    @Resource
    private ExamAnswerService service;

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<ExamAnswerOutInfo>> pageQuery(@RequestBody ExamAnswerPageQueryReq queryReq) {
        ExamAnswerQueryEntity examAnswerQueryEntity = converter.queryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<ExamAnswerEntity> pageResult = service.pageQuery(examAnswerQueryEntity, pageQueryEntity);
        PageResult<ExamAnswerOutInfo> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}
