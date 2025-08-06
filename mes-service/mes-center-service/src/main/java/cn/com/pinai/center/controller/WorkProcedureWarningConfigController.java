package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.WorkProcedureWarningConfigAddReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningConfigUpdateReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningEmailUpdateReq;
import cn.com.pinai.center.service.WorkProcedureWarningConfigService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.WorkProcedureWarningConfigOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureWarningEmailOutInfo;
import cn.hutool.core.collection.CollectionUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author junhe
 * @date 2024/05/23 14:53
 */
@RestController
@RequestMapping("/center/workProcedureWarningConfig")
@Api(tags = "工序良率预警配置")
@Slf4j
public class WorkProcedureWarningConfigController {

    @Resource
    private WorkProcedureWarningConfigService workProcedureWarningConfigService;


    @ApiOperation(value = "工序良率预警配置")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response<WorkProcedureWarningConfigOutInfo> add(@RequestBody @Validated WorkProcedureWarningConfigAddReq workProcedureWarningConfigAddReq) {
        return Response.ok(workProcedureWarningConfigService.addWorkProcedureWarningConfig(workProcedureWarningConfigAddReq));
    }

    @ApiOperation(value = "工序良率预警配置编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response<WorkProcedureWarningConfigOutInfo> update(@RequestBody @Validated WorkProcedureWarningConfigUpdateReq workProcedureWarningConfigUpdateReq) {
        return Response.ok(workProcedureWarningConfigService.updateWorkProcedureWarningConfig(workProcedureWarningConfigUpdateReq));
    }

    @ApiOperation(value = "查询最新良率预警配置信息")
    @GetMapping(value = "latestWarning")
    public Response<WorkProcedureWarningConfigOutInfo> latestWarning() {
        List<WorkProcedureWarningConfigOutInfo> workProcedureWarningConfigEntity = workProcedureWarningConfigService.queryAll();
        WorkProcedureWarningConfigOutInfo latestWarningConfig = new WorkProcedureWarningConfigOutInfo();
        if(!CollectionUtil.isEmpty(workProcedureWarningConfigEntity)) {
            latestWarningConfig = workProcedureWarningConfigEntity.get(0);
        }

        return Response.ok(latestWarningConfig);
    }


}
