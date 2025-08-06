package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ExamQuestionBankAddReq;
import cn.com.pinai.center.bean.api.req.ExamQuestionBankPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ExamQuestionBankOutInfo;
import cn.com.pinai.center.bean.entity.ExamQuestionBankEntity;
import cn.com.pinai.center.bean.entity.ExamQuestionBankQueryEntity;
import cn.com.pinai.center.converter.ExamQuestionBankConverter;
import cn.com.pinai.center.service.ExamQuestionBankService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

@RestController
@RequestMapping(value = "/center/examQuestionBank")
@Api(tags = "考试题库列表功能")
public class ExamQuestionBankController {

    @Resource
    private ExamQuestionBankConverter converter;
    @Resource
    private ExamQuestionBankService service;

    @ApiOperation(value = "批量添加")
    @PostMapping(value = "add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @LogAnnotation
    public Response<Integer> add(@ApiParam(value = "文件流对象, 接收数组格式", required = true) @RequestPart("files") MultipartFile[] files,
                                 @ApiParam(value = "试题类型(1图片题，2选择题，3判断题)", required = true) @RequestParam("questionType") String questionType,
                                 @ApiParam(value = "机种名称", required = true) @RequestParam("machineTypeName") String machineTypeName,
                                 @ApiParam(value = "考察范围", required = true) @RequestParam("scopeId") String scopeId,
                                 @ApiParam(value = "图片答案(OK、NG)", required = false) @RequestParam(value = "pictureResult", required = false) String pictureResult,
                                 @ApiParam(value = "是否是图片（1:是，0:否）", required = true) @RequestParam("isPicture") String isPicture) {
        // 创建一个 ExamQuestionBankAddReq 对象并手动赋值
        ExamQuestionBankAddReq req = new ExamQuestionBankAddReq();
        req.setQuestionType(questionType);
        req.setMachineTypeName(machineTypeName);
        req.setScopeId(scopeId);
        req.setPictureResult(pictureResult);
        req.setIsPicture(isPicture);
        return Response.ok(service.add(files, req));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(service.delete(id));
    }

    @ApiOperation(value = "根据题型、机种名称、考察范围查询总题数")
    @GetMapping(value = "countByType")
    @LogAnnotation
    public Response<Integer> delete(@ApiParam(value = "试题类型(1图片题，2选择题，3判断题)", required = true) @RequestParam("questionType") String questionType,
                                    @ApiParam(value = "机种名称", required = true) @RequestParam("machineTypeName") String machineTypeName,
                                    @ApiParam(value = "考察范围", required = true) @RequestParam("scopeId") String scopeId) {
        return Response.ok(service.countByType(questionType, machineTypeName, scopeId));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<ExamQuestionBankOutInfo>> pageQuery(@RequestBody ExamQuestionBankPageQueryReq queryReq) {
        ExamQuestionBankQueryEntity queryEntity = converter.queryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<ExamQuestionBankEntity> pageResult = service.pageQuery(queryEntity, pageQueryEntity);
        PageResult<ExamQuestionBankOutInfo> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}
