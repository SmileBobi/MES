package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.EquipmentYieldWarningOutput;
import cn.com.pinai.center.bean.api.resp.GaugeUpkeepWarningOutput;
import cn.com.pinai.center.bean.api.resp.GaugeYieldWarningOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.EquipmentYieldWarningConverter;
import cn.com.pinai.center.converter.GaugeUpkeepWarningConverter;
import cn.com.pinai.center.converter.GaugeYieldWarningConverter;
import cn.com.pinai.center.service.EquipmentYieldWarningService;
import cn.com.pinai.center.service.GaugeUpkeepWarningService;
import cn.com.pinai.center.service.GaugeYieldWarningService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.DateHelper;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.DateUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 治具保养预警 前端控制器
 * </p>
 *
 * @author linpl
 * @since 2022-02-22 09:51:48
 */
@RestController
@RequestMapping("/warning")
@Api(tags = "治具保养预警")
public class GaugeUpkeepWarningController {

    @Resource
    private GaugeUpkeepWarningService gaugeUpkeepWarningService;
    @Resource
    private GaugeUpkeepWarningConverter gaugeUpkeepWarningConverter;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "gaugeUpkeepWarningPageQuery")
    public Response<PageResult<GaugeUpkeepWarningOutput>> pageQuery(@RequestBody @Validated GaugeUpkeepWarningPageQueryReq
                                                                                gaugeUpkeepWarningPageQueryReq) {
        GaugeUpkeepWarningQueryEntity gaugeUpkeepWarningQueryEntity = gaugeUpkeepWarningConverter.gaugeUpkeepWarningDOQueryToEntity(gaugeUpkeepWarningPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeUpkeepWarningPageQueryReq.getPageIndex(), gaugeUpkeepWarningPageQueryReq.getPageSize());
        PageResult<GaugeUpkeepWarningEntity> pageResult = gaugeUpkeepWarningService.pageQuery(gaugeUpkeepWarningQueryEntity, pageQueryEntity);
        PageResult<GaugeUpkeepWarningOutput> result = gaugeUpkeepWarningConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "查询告警数量")
    @PostMapping(value = "getGaugeUpkeepWarningTotal")
    public Response<Long> getWarningTotal() {
        return Response.ok(gaugeUpkeepWarningService.getWarningTotal());
    }


}