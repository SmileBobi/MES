package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.AndonFeign;
import cn.com.pinai.center.bean.api.req.AndonAlarmReq;
import cn.com.pinai.center.bean.api.req.AndonQueryReq;
import cn.com.pinai.center.bean.api.req.AndonSignReq;
import cn.com.pinai.center.bean.api.resp.AndonOutput;
import cn.com.pinai.center.bean.entity.AndonQueryEntity;
import cn.com.pinai.center.bean.entity.MaintenancePersonnelEntity;
import cn.com.pinai.center.bean.entity.MaintenancePersonnelQueryEntity;
import cn.com.pinai.center.service.AndonService;
import cn.com.pinai.center.service.MaintenancePersonnelService;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/25 16:54
 */
@RestController
@RequestMapping("/andon")
@Slf4j
@Api(tags = "安灯")
public class AndonController implements AndonFeign {

    @Autowired
    private AndonService andonService;

    /**
     * 安灯告警
     * @param andonAlarmReq
     * @return
     */
    @PostMapping("sendAlarm")
    @ResponseBody
    public Response sendAlarm(@RequestBody AndonAlarmReq andonAlarmReq) {
        andonService.add(andonAlarmReq);
        return Response.OK_VOID;
    }

    /**
     * 维修签到
     * @param andonSignReq
     * @return
     */
    @PostMapping("maintainSignIn")
    @ResponseBody
    public Response maintainSignIn(@RequestBody AndonSignReq andonSignReq) {
        andonService.maintainSignIn(andonSignReq);
        return Response.OK_VOID;
    }

    /**
     * 解除告警
     * @param andonSignReq
     * @return
     */
    @PostMapping("maintainFinish")
    @ResponseBody
    public Response maintainFinish(@RequestBody AndonSignReq andonSignReq) {
        andonService.maintainFinish(andonSignReq);
        return Response.OK_VOID;
    }

    /**
     * 条件查询
     * @param andonQueryEntity
     * @return
     */
    @PostMapping("query")
    @ResponseBody
    public Response query(@RequestBody AndonQueryEntity andonQueryEntity){
        return Response.ok(andonService.query(andonQueryEntity));
    }

    /**
     * 单笔查询
     * @param id
     * @return
     */
    @PostMapping("queryById")
    @ResponseBody
    public Response queryById(String id){
        return Response.ok(andonService.queryById(id));
    }

    /**
     * 今日总数
     * @return
     */
    @PostMapping("getCountOfAllToday")
    @ResponseBody
    public Response getCountOfAllToday(){
        return Response.ok(andonService.getCountOfAllToday());
    }

    /**
     * 今日已处理
     * @return
     */
    @PostMapping("getCountOfRemovedToday")
    @ResponseBody
    public Response getCountOfRemovedToday(){
        return Response.ok(andonService.getCountOfRemovedToday());
    }

    /**
     * 今日未处理
     * @return
     */
    @PostMapping("getCountOfUnRemovedToday")
    @ResponseBody
    public Response getCountOfUnRemovedToday(){
        return Response.ok(andonService.getCountOfUnRemovedToday());
    }

    @Override
    public Response<PageResult<AndonOutput>> pageQuery(AndonQueryReq param) {
        return null;
    }

    @Override
    public Response<List<AndonOutput>> queryList(AndonQueryReq andonQueryReq) {
        return Response.ok(andonService.queryForExport(andonQueryReq));
    }
}
