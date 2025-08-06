package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.service.WorkProcedureWarningEmailService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureWarningEmailOutInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author junhe
 * @date 2024/05/23 14:53
 */
@RestController
@RequestMapping("/center/workProcedureWarningEmail")
@Api(tags = "工序良率预警邮件通知信息管理")
@Slf4j
public class WorkProcedureWarningEmailController  {

    @Resource
    private WorkProcedureWarningEmailService workProcedureWarningEmailService;


    @ApiOperation(value = "新增预警邮箱")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response<WorkProcedureWarningEmailOutInfo> add(@RequestBody @Validated WorkProcedureWarningEmailAddReq workProcedureWarningEmailAddReq) {
        return Response.ok(workProcedureWarningEmailService.addWorkProcedureWarningEmail(workProcedureWarningEmailAddReq));
    }

    @ApiOperation(value = "预警邮箱编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response<WorkProcedureWarningEmailOutInfo> update(@RequestBody @Validated WorkProcedureWarningEmailUpdateReq workProcedureWarningEmailUpdateReq) {
        return Response.ok(workProcedureWarningEmailService.updateWorkProcedureWarningEmail(workProcedureWarningEmailUpdateReq));
    }

    @ApiOperation(value = "预警邮箱删除")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam("id") String id) {
        workProcedureWarningEmailService.delete(id);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "预警邮箱列表查询")
    @PostMapping("pageQuery")
    @ResponseBody
    public Response<PageResult<WorkProcedureWarningEmailOutInfo>> pageQuery(@RequestBody @Validated WorkProcedureWarningEmailQueryReq workProcedureWarningEmailQueryReq){
        return Response.ok(workProcedureWarningEmailService.workProcedureWarningEmailQuery(workProcedureWarningEmailQueryReq));
    }


}
