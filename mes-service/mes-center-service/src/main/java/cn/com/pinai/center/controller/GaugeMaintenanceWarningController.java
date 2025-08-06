package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.GaugeMaintenanceWarningPageQueryReq;
import cn.com.pinai.center.bean.api.req.GaugeMaintenanceWarningPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeMaintenanceWarningOutput;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningQueryEntity;
import cn.com.pinai.center.converter.GaugeMaintenanceWarningConverter;
import cn.com.pinai.center.converter.GaugeMaintenanceWarningConverter;
import cn.com.pinai.center.service.GaugeMaintenanceWarningService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 治具维修预警 前端控制器
 * </p>
 *
 * @author junhe
 * @since 2024-03-5 09:51:48
 */
@RestController
@RequestMapping("/warning")
@Api(tags = "治具维修预警")
public class GaugeMaintenanceWarningController {

    @Resource
    private GaugeMaintenanceWarningService gaugeMaintenanceWarningService;
    @Resource
    private GaugeMaintenanceWarningConverter gaugeMaintenanceWarningConverter;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "gaugeMaintenanceWarningPageQuery")
    public Response<PageResult<GaugeMaintenanceWarningOutput>> pageQuery(@RequestBody @Validated GaugeMaintenanceWarningPageQueryReq
                                                                                gaugeMaintenanceWarningPageQueryReq) {
        GaugeMaintenanceWarningQueryEntity gaugeMaintenanceWarningQueryEntity = gaugeMaintenanceWarningConverter.gaugeMaintenanceWarningDOQueryToEntity(gaugeMaintenanceWarningPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeMaintenanceWarningPageQueryReq.getPageIndex(), gaugeMaintenanceWarningPageQueryReq.getPageSize());
        PageResult<GaugeMaintenanceWarningEntity> pageResult = gaugeMaintenanceWarningService.pageQuery(gaugeMaintenanceWarningQueryEntity, pageQueryEntity);
        PageResult<GaugeMaintenanceWarningOutput> result = gaugeMaintenanceWarningConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "查询告警数量")
    @PostMapping(value = "getGaugeMaintenanceWarningTotal")
    public Response<Long> getWarningTotal() {
        return Response.ok(gaugeMaintenanceWarningService.getWarningTotal());
    }


}