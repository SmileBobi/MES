package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.FactoryAddReq;
import cn.com.pinai.center.bean.api.req.FactoryHandleReq;
import cn.com.pinai.center.bean.api.req.FactoryQueryReq;
import cn.com.pinai.center.bean.api.req.FactoryUpdateReq;
import cn.com.pinai.center.service.FactoryServicel;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.FactoryOutInfo;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author sw
 * @date 2021/12/24 9:45
 */
@RestController
@RequestMapping("/center/factory")
@Slf4j
@Api(tags = "工厂管理")
public class FactoryController {

    @Resource
    private FactoryServicel factoryService;

    @ApiOperation(value = "工厂列表查询")
    @PostMapping("pageQuery")
    @ResponseBody
    public Response<PageResult<FactoryOutInfo>> pageQuery(@RequestBody @Validated FactoryQueryReq factoryQueryReq){
        return Response.ok(factoryService.factoryQuery(factoryQueryReq));
    }

    @ApiOperation(value = "工厂新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response<FactoryOutInfo> factoryAdd(@RequestBody @Validated FactoryAddReq factoryAddReq) {
        return Response.ok(factoryService.addFactory(factoryAddReq));
    }

    @ApiOperation(value = "工厂编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response<FactoryOutInfo> factoryUpdate(@RequestBody @Validated FactoryUpdateReq factoryUpdateReq) {
        return Response.ok(factoryService.updateFactory(factoryUpdateReq));
    }

    @ApiOperation(value = "工厂处理（审核,反审核,删除）")
    @PostMapping(value = "handle")
    @LogAnnotation
    public Response<HandleResultOutInfo> factoryDelete(@RequestBody @Validated FactoryHandleReq factoryHandleReq) {
        return Response.ok(factoryService.handleFactory(factoryHandleReq));
    }

    @ApiOperation(value = "已审核工厂查询")
    @GetMapping(value = "factoryQueryAll")
    public Response<List<FactoryOutInfo>> factoryQueryAll() {
        return Response.ok(factoryService.factoryQueryAll());
    }
}
