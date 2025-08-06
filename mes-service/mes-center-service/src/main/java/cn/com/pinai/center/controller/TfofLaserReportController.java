package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.TfofLaserReportReq;
import cn.com.pinai.center.bean.entity.TfofLaserReportEntity;
import cn.com.pinai.center.constant.OtherReportTypeConstant;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/center/tfofReport")
@Api(tags = "3514焊接线激光焊接报工")
public class TfofLaserReportController {

    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;


    @ApiOperation(value = "激光焊接报工")
    @PostMapping(value = "laserReport")
    @LogAnnotation
    public Response laserReport(@RequestBody TfofLaserReportReq laserReportReq) {
        TfofLaserReportEntity laserReportEntity = materialProduceReportConverter.tfofLaserReportReqToProductLaserReportEntity(laserReportReq);
        laserReportEntity.setReportType(OtherReportTypeConstant.LASER);
        return materialProduceReportService.tfofLaserReport(laserReportEntity);
    }

}
