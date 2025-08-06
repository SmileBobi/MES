package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.EquipmentWarningFeign;
import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.EquipmentWarningOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.EquipmentWarningConverter;
import cn.com.pinai.center.service.EquipmentWarningServiceI;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 机器类型的控制器
 *
 * @author pinai
 * @date 2021/12/21
 */
@RestController
@RequestMapping(value = "equipmentWarning")
@Slf4j
@Api(tags = "设备异常管理")
public class EquipmentWarningController implements EquipmentWarningFeign {

    @Autowired
    private EquipmentWarningServiceI equipmentWarningServiceI;

    @Resource
    private EquipmentWarningConverter equipmentWarningConverter;

    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@Validated @RequestBody EquipmentWarningAddReq req) {
        EquipmentWarningEntity entity = equipmentWarningConverter.addReqToEntity(req);
        equipmentWarningServiceI.add(entity);
        return Response.OK_VOID;
    }


    @Override
    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<EquipmentWarningOutput>> pageQuery(@RequestBody @Validated EquipmentWarningPageQueryReq equipmentWarningPageQueryReq) {
        EquipmentWarningQueryEntity equipmentWarningQueryEntity = equipmentWarningConverter.equipmentWarningDOQueryToEntity(equipmentWarningPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(equipmentWarningPageQueryReq.getPageIndex(), equipmentWarningPageQueryReq.getPageSize());
        PageResult<EquipmentWarningEntity> pageResult = equipmentWarningServiceI.pageQuery(equipmentWarningQueryEntity,pageQueryEntity);
        PageResult<EquipmentWarningOutput> result = equipmentWarningConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "设备异常列表导出")
    public Response<List<EquipmentWarningOutput>> queryList(EquipmentWarningPageQueryReq req) {
        EquipmentWarningQueryEntity entity = equipmentWarningConverter.equipmentWarningDOQueryToEntity(req);
        List<EquipmentWarningEntity> pageResult = equipmentWarningServiceI.listQuery(entity);
        List<EquipmentWarningOutput> result = equipmentWarningConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "根据id查询异常信息")
    @PostMapping(value = "getOneById")
    public Response<EquipmentWarningEntity> getOneById(@RequestParam("id") Long id) {
        EquipmentWarningEntity entity = equipmentWarningServiceI.getOneById(id);
        return Response.ok(entity);
    }

}
