package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.GaugeMaintenanceRecordPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeMaintenanceRecordOutput;
import cn.com.pinai.center.bean.entity.GaugeFileDetailsEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordQueryEntity;
import cn.com.pinai.center.converter.GaugeMaintenanceRecordConverter;
import cn.com.pinai.center.service.GaugeMaintenanceRecordService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

/**
 * <p>
 * 治具维修记录 前端控制器
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@RestController
@RequestMapping("/center/gaugeMaintenanceRecord")
@Api(tags = "治具维修记录管理")
public class GaugeMaintenanceRecordController {

    @Resource
    private GaugeMaintenanceRecordService gaugeMaintenanceRecordService;

    @Resource
    private GaugeMaintenanceRecordConverter gaugeMaintenanceRecordConverter;

    @PostMapping(value = "uploadFile")
    @LogAnnotation
    @ApiOperation(value = "上传文件")
    public Response<GaugeFileDetailsEntity> uploadFile(@RequestParam("fileType") String fileType, @RequestParam("file") MultipartFile file) {
        return Response.ok(gaugeMaintenanceRecordService.uploadFile(fileType, file));
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<GaugeMaintenanceRecordOutput>> pageQuery(@RequestBody @Validated GaugeMaintenanceRecordPageQueryReq gaugeMaintenanceRecordPageQueryReq) {
        GaugeMaintenanceRecordQueryEntity gaugeQueryEntity = gaugeMaintenanceRecordConverter.gaugeMaintenanceRecordPageQueryReqDOQueryToEntity(gaugeMaintenanceRecordPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeMaintenanceRecordPageQueryReq.getPageIndex(), gaugeMaintenanceRecordPageQueryReq.getPageSize());
        PageResult<GaugeMaintenanceRecordEntity> pageResult = gaugeMaintenanceRecordService.pageQuery(gaugeQueryEntity, pageQueryEntity);
        PageResult<GaugeMaintenanceRecordOutput> result = gaugeMaintenanceRecordConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}