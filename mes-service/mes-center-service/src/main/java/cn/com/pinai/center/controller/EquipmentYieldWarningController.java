package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.EquipmentYieldWarningQueryReq;
import cn.com.pinai.core.helper.DateHelper;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.DateUtil;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import cn.com.pinai.center.service.EquipmentYieldWarningService;
import cn.com.pinai.center.bean.api.req.EquipmentYieldWarningPageQueryReq;
import cn.com.pinai.center.bean.api.resp.EquipmentYieldWarningOutput;
import cn.com.pinai.center.bean.entity.EquipmentYieldWarningEntity;
import cn.com.pinai.center.bean.entity.EquipmentYieldWarningQueryEntity;
import cn.com.pinai.center.converter.EquipmentYieldWarningConverter;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 设备良率预警 前端控制器
 * </p>
 *
 * @author linpl
 * @since 2022-02-22 09:51:48
 */
@RestController
@RequestMapping("/warning")
@Api(tags = "设备良率预警")
public class EquipmentYieldWarningController {

    @Resource
    private EquipmentYieldWarningService equipmentYieldWarningService;
    @Resource
    private EquipmentYieldWarningConverter equipmentYieldWarningConverter;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "equipmentYieldPageQuery")
    public Response<PageResult<EquipmentYieldWarningOutput>> pageQuery(@RequestBody @Validated EquipmentYieldWarningPageQueryReq
                                                                               equipmentYieldWarningPageQueryReq) {
        EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity = equipmentYieldWarningConverter.equipmentYieldWarningDOQueryToEntity(equipmentYieldWarningPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(equipmentYieldWarningPageQueryReq.getPageIndex(), equipmentYieldWarningPageQueryReq.getPageSize());
        PageResult<EquipmentYieldWarningEntity> pageResult = equipmentYieldWarningService.pageQuery(equipmentYieldWarningQueryEntity,
                pageQueryEntity);
        PageResult<EquipmentYieldWarningOutput> result = equipmentYieldWarningConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "查询告警数量")
    @PostMapping(value = "getTodayEquipmentYieldWarningTotal")
    public Response<Long> getWarningTotal(@RequestBody EquipmentYieldWarningQueryReq equipmentYieldWarningQueryEntity) {
        EquipmentYieldWarningQueryEntity queryEntity =
                equipmentYieldWarningConverter.equipmentYieldWarningDOQueryToEntity(equipmentYieldWarningQueryEntity);
        queryEntity.setWarningTimeInterval(
                ListUtil.toList(DateUtil.offsetHour(DateHelper.getTodayEightClock(), -8), DateUtil.offsetHour(new Date(), -8))
        );
        return Response.ok(equipmentYieldWarningService.getWarningTotal(queryEntity));
    }

    @ApiOperation(value = "查询告警列表")
    @PostMapping(value = "list")
    public Response<List<EquipmentYieldWarningOutput>> list(@RequestBody EquipmentYieldWarningQueryReq equipmentYieldWarningQueryEntity) {
        EquipmentYieldWarningQueryEntity queryEntity =
                equipmentYieldWarningConverter.equipmentYieldWarningDOQueryToEntity(equipmentYieldWarningQueryEntity);
        List<EquipmentYieldWarningEntity> list = equipmentYieldWarningService.list(queryEntity);
        return Response.ok(equipmentYieldWarningConverter.entitiesToOutList(list));
    }

}