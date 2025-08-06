package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.StationYieldWarningFeign;
import cn.com.pinai.center.bean.api.req.StationYieldWarningPageQueryReq;
import cn.com.pinai.center.bean.api.resp.StationYieldWarningOutput;
import cn.com.pinai.center.bean.entity.StationYieldWarningEntity;
import cn.com.pinai.center.bean.entity.StationYieldWarningQueryEntity;
import cn.com.pinai.center.converter.StationYieldWarningConverter;
import cn.com.pinai.center.service.StationYieldWarningService;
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
import java.util.List;

/**
 * <p>
 * 工站良率预警 前端控制器
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
@RestController
@RequestMapping("/stationWarning")
@Api(tags = "工站良率预警")
public class StationYieldWarningController implements StationYieldWarningFeign {

    @Resource
    private StationYieldWarningService stationYieldWarningService;
    @Resource
    private StationYieldWarningConverter stationYieldWarningConverter;

    @Override
    @ApiOperation(value = "分页查询")
    @PostMapping(value = "gaugeYieldPageQuery")
    public Response<PageResult<StationYieldWarningOutput>> pageQuery(@RequestBody @Validated StationYieldWarningPageQueryReq stationYieldWarningPageQueryReq) {
        StationYieldWarningQueryEntity gaugeYieldWarningQueryEntity = stationYieldWarningConverter.stationYieldWarningDOQueryToEntity(stationYieldWarningPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(stationYieldWarningPageQueryReq.getPageIndex(), stationYieldWarningPageQueryReq.getPageSize());
        PageResult<StationYieldWarningEntity> pageResult = stationYieldWarningService.pageQuery(gaugeYieldWarningQueryEntity, pageQueryEntity);
        PageResult<StationYieldWarningOutput> result = stationYieldWarningConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    public Response<List<StationYieldWarningOutput>> queryList(StationYieldWarningPageQueryReq stationYieldWarningPageQueryReq) {
        StationYieldWarningQueryEntity gaugeYieldWarningQueryEntity = stationYieldWarningConverter.stationYieldWarningDOQueryToEntity(stationYieldWarningPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(stationYieldWarningPageQueryReq.getPageIndex(), stationYieldWarningPageQueryReq.getPageSize());
        List<StationYieldWarningEntity> pageResult = stationYieldWarningService.listQuery(gaugeYieldWarningQueryEntity, pageQueryEntity);
        List<StationYieldWarningOutput> result = stationYieldWarningConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }
}