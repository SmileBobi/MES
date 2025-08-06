package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.AlarmComparisonEntity;
import cn.com.pinai.center.bean.entity.AlarmComparisonQueryEntity;
import cn.com.pinai.center.service.AlarmComparisonService;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/alarmComparison")
@Slf4j
@Api(tags = "告警信息对照表")
public class AlarmComparisonController {

    @Autowired
    private AlarmComparisonService alarmComparisonService;

    /**
     * 新增
     * @param entity
     * @return
     */
    @PostMapping("add")
    @ResponseBody
    public Response add(@RequestBody AlarmComparisonEntity entity){
        alarmComparisonService.add(entity);
        return Response.OK_VOID;
    }

    /**
     * 编辑
     * @param entity
     * @return
     */
    @PostMapping("edit")
    @ResponseBody
    public Response edit(@RequestBody AlarmComparisonEntity entity){
        alarmComparisonService.edit(entity);
        return Response.OK_VOID;
    }

    /**
     * 删除
     * @param id
     * @return
     */
    @PostMapping("del")
    public Response del(String id){
        alarmComparisonService.del(id);
        return Response.OK_VOID;
    }

    /**
     * 条件查询
     * @param entity
     * @return
     */
    @PostMapping("query")
    public Response query(@RequestBody AlarmComparisonQueryEntity entity){
        return Response.ok(alarmComparisonService.query(entity));
    }

    /**
     * 单笔查询
     * @param id
     * @return
     */
    @PostMapping("queryById")
    public Response queryById(String id){
        return Response.ok(alarmComparisonService.queryById(id));
    }
}
