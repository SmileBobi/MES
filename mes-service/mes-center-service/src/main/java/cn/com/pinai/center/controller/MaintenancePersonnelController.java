package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.MaintenancePersonnelEntity;
import cn.com.pinai.center.bean.entity.MaintenancePersonnelQueryEntity;
import cn.com.pinai.center.service.MaintenancePersonnelService;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/25 16:54
 */
@RestController
@RequestMapping("/maintenancePersonnel")
@Slf4j
@Api(tags = "维修人员")
public class MaintenancePersonnelController {

    @Autowired
    private MaintenancePersonnelService service;

    /**
     * 新增
     * @param entity
     * @return
     */
    @PostMapping("add")
    @ResponseBody
    public Response add(@RequestBody MaintenancePersonnelEntity entity) {
        service.add(entity);
        return Response.OK_VOID;
    }

    /**
     * 编辑
     * @param entity
     * @return
     */
    @PostMapping("edit")
    @ResponseBody
    public Response edit(@RequestBody MaintenancePersonnelEntity entity){
        service.edit(entity);
        return Response.OK_VOID;
    }

    /**
     * 删除
     * @param id
     * @return
     */
    @PostMapping("del")
    @ResponseBody
    public Response del(@RequestParam("id")String id){
        service.del(id);
        return Response.OK_VOID;
    }

    /**
     * 条件检索
     * @param entity
     * @return
     */
    @PostMapping("query")
    @ResponseBody
    public Response query(@RequestBody MaintenancePersonnelQueryEntity entity){
        return service.query(entity);
    }

    /**
     * 单笔查询
     * @param id
     * @return
     */
    @PostMapping("queryById")
    @ResponseBody
    public Response queryById(@RequestParam("id")String id){
        return service.queryById(id);
    }

    /**
     * 账号查询
     * @param personalNo
     * @return
     */
    @PostMapping("queryByPersonalNo")
    @ResponseBody
    public Response queryByPersonalNo(@RequestParam("personalNo")String personalNo){
        return service.queryByPersonalNo(personalNo);
    }
}
