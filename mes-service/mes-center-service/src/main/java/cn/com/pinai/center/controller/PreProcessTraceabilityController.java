package cn.com.pinai.center.controller;


//import cn.com.pinai.center.api.feign.PreProcessTraceabilityFeign;
import cn.com.pinai.center.bean.api.req.PreProcessTraceabilityQueryReq;
import cn.com.pinai.center.bean.api.resp.PreProcessTraceabilityOutInfo;
import cn.com.pinai.center.service.AppearanceCheckService;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.util.List;

/**
* <p>
* 前制程追溯 前端控制器
* </p>
*
* @author sw
* @since 2024-07-22 10:45:08
*/
@RestController
@RequestMapping("/center/preProcessTraceability")
@Api(tags = "前制程追溯管理")
public class PreProcessTraceabilityController {

    @Resource
    private AppearanceCheckService appearanceCheckService;

    @PostMapping(value = "preProcessTraceability")
    @ApiOperation(value = "前制程追溯")
    public Response<List<PreProcessTraceabilityOutInfo>> preProcessTraceability(@RequestParam("materialProductionCode") @NotBlank(message = "序列号不能为空") String materialProductionCode) {
        return Response.ok(appearanceCheckService.preProcessTraceability(materialProductionCode));
    }

//    @Override
//    public Response<PageResult<PreProcessTraceabilityOutInfo>> pageQuery(PreProcessTraceabilityQueryReq param) {
//        return null;
//    }
//
//    @Override
//    public Response<List<PreProcessTraceabilityOutInfo>> queryList(PreProcessTraceabilityQueryReq param) {
//        return Response.ok(appearanceCheckService.preProcessTraceability(param.getMaterialProductionCode()));
//    }
}