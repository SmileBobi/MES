package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.CustomSwitchEntity;
import cn.com.pinai.center.repository.CustomSwitchRepository;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 自定义开关控制器
 *
 * @author ljz
 * @date 2024/10/31
 * @description 自定义开关控制器
 */
@RestController
@RequestMapping("/center/customSwitch")
@Api(tags = "自定义开关")
public class CustomSwitchController {

    @Resource
    private CustomSwitchRepository repository;

    @ApiOperation(value = "获取自定义开关")
    @GetMapping(value = "getOneByCategory")
    @LogAnnotation
    public Response<CustomSwitchEntity> getOneByCategory(@RequestParam("category") String category) {
        return Response.ok(repository.getOneByCategory(category));
    }

    @ApiOperation(value = "获取所有开关")
    @GetMapping(value = "listAll")
    @LogAnnotation
    public Response<List<CustomSwitchEntity>> listAll() {
        return Response.ok(repository.listAll());
    }

    @ApiOperation(value = "修改自定义开关")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response<Boolean> editCustomSwitch(@RequestParam("category") String category, @RequestParam("status") String status) {
        return Response.ok(repository.edit(category, status));
    }

}
