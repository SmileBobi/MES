package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.GaugeYieldWarningPageQueryReq;
import cn.com.pinai.center.bean.api.req.GaugeYieldWarningQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeYieldWarningOutput;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningQueryEntity;
import cn.com.pinai.center.converter.GaugeYieldWarningConverter;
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
 * 冶具良率预警 前端控制器
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
@RestController
@RequestMapping("/warning")
@Api(tags = "设备良率预警")
public class GaugeYieldWarningController {

    @Resource
    private GaugeYieldWarningService gaugeYieldWarningService;
    @Resource
    private GaugeYieldWarningConverter gaugeYieldWarningConverter;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "gaugeYieldPageQuery")
    public Response<PageResult<GaugeYieldWarningOutput>> pageQuery(@RequestBody @Validated GaugeYieldWarningPageQueryReq
                                                                           gaugeYieldWarningPageQueryReq) {
        GaugeYieldWarningQueryEntity gaugeYieldWarningQueryEntity = gaugeYieldWarningConverter.gaugeYieldWarningDOQueryToEntity(gaugeYieldWarningPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeYieldWarningPageQueryReq.getPageIndex(), gaugeYieldWarningPageQueryReq.getPageSize());
        PageResult<GaugeYieldWarningEntity> pageResult = gaugeYieldWarningService.pageQuery(gaugeYieldWarningQueryEntity, pageQueryEntity);
        PageResult<GaugeYieldWarningOutput> result = gaugeYieldWarningConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "查询告警数量")
    @PostMapping(value = "getTodayGaugeYieldWarningTotal")
    public Response<Long> getWarningTotal(@RequestBody GaugeYieldWarningQueryReq gaugeYieldWarningQueryEntity) {
        GaugeYieldWarningQueryEntity queryEntity = gaugeYieldWarningConverter.gaugeYieldWarningDOQueryToEntity(gaugeYieldWarningQueryEntity);
        queryEntity.setWarningTimeInterval(ListUtil.toList(DateUtil.offsetHour(DateHelper.getTodayEightClock(), -8), DateUtil.offsetHour(new Date(), -8)));
        return Response.ok(gaugeYieldWarningService.getWarningTotal(queryEntity));
    }

    @ApiOperation(value = "查询告警列表")
    @PostMapping(value = "gaugeWaringList")
    public Response<List<GaugeYieldWarningOutput>> list(@RequestBody GaugeYieldWarningQueryReq gaugeYieldWarningQueryEntity) {
        GaugeYieldWarningQueryEntity queryEntity = gaugeYieldWarningConverter.gaugeYieldWarningDOQueryToEntity(gaugeYieldWarningQueryEntity);
        List<GaugeYieldWarningEntity> list = gaugeYieldWarningService.list(queryEntity);
        return Response.ok(gaugeYieldWarningConverter.entitiesToOutList(list));
    }

}