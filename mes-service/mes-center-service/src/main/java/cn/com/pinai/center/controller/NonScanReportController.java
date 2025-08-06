package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.NonScanReportFeign;
import cn.com.pinai.center.bean.api.req.NonScanReportReq;
import cn.com.pinai.center.bean.api.resp.NonScanReportOutput;
import cn.com.pinai.center.bean.entity.NonScanReportEntity;
import cn.com.pinai.center.bean.entity.NonScanReportQueryEntity;
import cn.com.pinai.center.service.NonScanReportService;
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
 * @Date: create in 2023/1/28 14:24
 */

@RestController
@RequestMapping("/nonScanReport")
@Slf4j
@Api(tags = "非扫码报工")
public class NonScanReportController implements NonScanReportFeign {

    @Autowired
    private NonScanReportService service;

    /**
     * 报工
     * @param entity
     * @return
     */
    @PostMapping("report")
    @ResponseBody
    public Response report(@RequestBody NonScanReportEntity entity){
        service.report(entity);
        return Response.OK_VOID;
    }

    /**
     * 获取转入数量
     * @param orderId
     * @param workProcedureId
     * @return
     */
    @PostMapping("getSwitchToNum")
    @ResponseBody
    public Response getSwitchToNum(String orderId,String workProcedureId){
        return Response.ok(service.getSwitchToNum(orderId,workProcedureId));
    }

    /**
     * 获取当前工序ok数量
     * @param orderId
     * @param workProcedureId
     * @return
     */
    @PostMapping("getCurrentPassNum")
    @ResponseBody
    public Response getCurrentPassNum(String orderId,String workProcedureId){
        return Response.ok(service.getCurrentPassNum(orderId,workProcedureId));
    }

    /**
     * 条件查询
     * @param nonScanReportQueryEntity
     * @return
     */
    @PostMapping("query")
    @ResponseBody
    public Response query(@RequestBody NonScanReportQueryEntity nonScanReportQueryEntity){
        return Response.ok(service.query(nonScanReportQueryEntity));
    }

    /**
     *  通过物料编码获取非扫码报工工序
     * @param materialCode
     * @return
     */
    @PostMapping("getNonScanWorkProcedure")
    @ResponseBody
    public Response getNonScanWorkProcedure(String materialCode){
        return Response.ok(service.getNonScanWorkProcedure(materialCode));
    }

    @Override
    public Response<PageResult<NonScanReportOutput>> pageQuery(NonScanReportReq param) {
        return null;
    }

    @Override
    public Response<List<NonScanReportOutput>> queryList(NonScanReportReq param) {
        return Response.ok(service.queryForExport(param));
    }
}
