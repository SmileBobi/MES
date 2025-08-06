package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ElectricalMeasurement3595PageQueryReq;
import cn.com.pinai.center.bean.entity.EquipmentEntity;
import cn.com.pinai.center.bean.entity.ProductionLineEntity;
import cn.com.pinai.center.bean.entity.TElectricalMeasurement3595;
import cn.com.pinai.center.bean.entity.TElectricalMeasurement3595DTO;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.EquipmentResponseCode;
import cn.com.pinai.center.repository.EquipmentRepository;
import cn.com.pinai.center.repository.ProductionLineRepositoty;
import cn.com.pinai.center.service.ITElectricalMeasurement3595Service;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 3595电测机报工数据
 * @author Lenovo
 */
@RestController
@RequestMapping(value = "/center/electricalMeasurement")
@Api(tags = "3595电测控制器")
public class ElectricalMeasurementController {
    @Resource
    private ITElectricalMeasurement3595Service electricalMeasurement3595Service;
    @Resource
    private EquipmentRepository equipmentRepository;
    @Resource
    private ProductionLineRepositoty productionLineRepositoty;
    /**
     * 新增电测数据
     */
    @PostMapping(value = "/add")
    public Response<Boolean> add(@RequestBody TElectricalMeasurement3595DTO entity){
        EquipmentEntity equipment = equipmentRepository.getEntityByEquipmentId(entity.getEquipmentId());
        Assert.notNull(equipment, BasicDataResponseCode.EQUIPMENT_IS_NULL);
        ProductionLineEntity line = productionLineRepositoty.getEntityByProductionLinId(equipment.getProductionLineId());
        Assert.notNull(line, EquipmentResponseCode.PRODUCTION_IS_NULL);
        TElectricalMeasurement3595 em = new TElectricalMeasurement3595();
        em.setEquipmentId(equipment.getEquipmentId());
        em.setEquipmentName(equipment.getName());
        em.setProductionLineId(line.getProductionLineId());
        em.setProductionLineName(line.getName());
        em.setMachineTypeId(line.getMachineTypeId());
        em.setMachineTypeName(line.getMachineTypeId());
        em.setResistanceUpperLimit1(entity.getResistanceUpperLimit1());
        em.setResistanceLowerLimit1(entity.getResistanceLowerLimit1());
        em.setResistanceUpperLimit2(entity.getResistanceUpperLimit2());
        em.setResistanceLowerLimit2(entity.getResistanceLowerLimit2());
        em.setResistanceValue1(entity.getResistanceValue1());
        em.setResistanceValue2(entity.getResistanceValue2());
        em.setResult(entity.getResult());
        return Response.ok(electricalMeasurement3595Service.save(em));
    }

    /**
     * 分页查询
     * @param queryReq
     * @return
     */
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<TElectricalMeasurement3595>> pageQuery(@RequestBody ElectricalMeasurement3595PageQueryReq queryReq) {
        Page<TElectricalMeasurement3595> list = electricalMeasurement3595Service.selectTElectricalMeasurement3595List(queryReq);
        PageResult<TElectricalMeasurement3595> pageResult = PageResult.empty();
        if (list != null) {
            pageResult = new PageResult<>(list.getCurrent(), list.getSize(), list.getTotal(), list.getRecords());
        }
        return Response.ok(pageResult);
    }

}
