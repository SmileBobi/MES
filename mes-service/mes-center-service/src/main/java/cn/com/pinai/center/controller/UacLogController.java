package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.UacLogPageQueryReq;
import cn.com.pinai.center.bean.api.resp.UacLogOutput;
import cn.com.pinai.center.bean.entity.UacLogEntity;
import cn.com.pinai.center.bean.entity.UacLogQueryEntity;
import cn.com.pinai.center.converter.UacLogConverter;
import cn.com.pinai.center.service.UacLogService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.HttpHeaders;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * <p>
 * 日志表 前端控制器
 * </p>
 *
 * @author linpl
 * @since 2022-01-19 21:02:32
 */
@RestController
@RequestMapping("/center/log")
@Api(tags = "日志")
public class UacLogController {

    @Resource
    private UacLogService uacLogService;
    @Resource
    private UacLogConverter uacLogConverter;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<UacLogOutput>> pageQuery(@RequestBody @Validated UacLogPageQueryReq
                                                                uacLogPageQueryReq) {
        UacLogQueryEntity uacLogQueryEntity = uacLogConverter.uacLogDOQueryToEntity(uacLogPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(uacLogPageQueryReq.getPageIndex(), uacLogPageQueryReq.getPageSize());
        PageResult<UacLogEntity> pageResult = uacLogService.pageQuery(uacLogQueryEntity,
                pageQueryEntity);
        PageResult<UacLogOutput> result = uacLogConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }


    @ApiOperation(value = "日志信息")
    @PostMapping(value = "/logDetail")
    public Response<String> logDetail(@RequestBody @Validated UacLogPageQueryReq uacLogPageQueryReq, HttpServletResponse response) {
        UacLogQueryEntity uacLogQueryEntity = uacLogConverter.uacLogDOQueryToEntity(uacLogPageQueryReq);
        List<UacLogEntity> data = uacLogService.listQuery(uacLogQueryEntity);
        for (UacLogEntity datum : data) {
            //  "responseData": "{\"code\":\"600010\",\"message\":\"不允许重复报工\",\"success\":false}",
            // 获取responseData字符串里的message字段
            String message = JSON.parseObject(datum.getResponseData()).getString("message");
            datum.setResponseData(message);
        }

        response.setContentType("application/vnd.ms-excel");
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=日志信息");
        ExcelWriter excelWriter = null;
        try {
            excelWriter = EasyExcel.write(response.getOutputStream(), UacLogEntity.class).build();
            excelWriter.write(data, EasyExcel.writerSheet(0, "日志信息").build());
        } catch (Exception e) {
            // 处理异常
            e.printStackTrace();
        } finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        return Response.ok("导出成功");
    }

}