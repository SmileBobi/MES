package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.ElectricalMeasurement3595PageQueryReq;
import cn.com.pinai.center.bean.entity.ElectricalMeasurement3595QueryEntity;
import cn.com.pinai.center.bean.entity.TElectricalMeasurement3595;
import cn.com.pinai.center.mapper.TElectricalMeasurement3595Mapper;
import cn.com.pinai.center.service.ITElectricalMeasurement3595Service;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
/**
 * 3595电测数据Service业务层处理
 * 
 * @author pinai
 * @date 2025-04-25
 */
@Service
public class TElectricalMeasurement3595ServiceImpl extends ServiceImpl<TElectricalMeasurement3595Mapper, TElectricalMeasurement3595> implements ITElectricalMeasurement3595Service
{
    @Resource
    private TElectricalMeasurement3595Mapper tElectricalMeasurement3595Mapper;

    /**
     * 查询3595电测数据列表
     * 
     * @param tElectricalMeasurement3595 3595电测数据
     * @return 3595电测数据
     */
    @Override
    public Page<TElectricalMeasurement3595> selectTElectricalMeasurement3595List(ElectricalMeasurement3595PageQueryReq tElectricalMeasurement3595)
    {
        ElectricalMeasurement3595QueryEntity queryEntity =  new ElectricalMeasurement3595QueryEntity();
        queryEntity.setEquipmentId(tElectricalMeasurement3595.getEquipmentId());
        queryEntity.setEquipmentName(tElectricalMeasurement3595.getEquipmentName());
        queryEntity.setProductionLineId(tElectricalMeasurement3595.getProductionLineId());
        queryEntity.setProductionLineName(tElectricalMeasurement3595.getProductionLineName());
        queryEntity.setMachineTypeId(tElectricalMeasurement3595.getMachineTypeId());
        queryEntity.setMachineTypeName(tElectricalMeasurement3595.getMachineTypeName());
        queryEntity.setResult(tElectricalMeasurement3595.getResult());
        queryEntity.setCreateTimeInterval(tElectricalMeasurement3595.getCreateTimeInterval());
        LambdaQueryWrapper<TElectricalMeasurement3595> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(TElectricalMeasurement3595::getCreateTime);
        Page<TElectricalMeasurement3595> page = new Page<>(tElectricalMeasurement3595.getPageIndex(), tElectricalMeasurement3595.getPageSize());
        Page<TElectricalMeasurement3595> pageResult = page(page,queryWrapper);
        return pageResult;
    }
}
