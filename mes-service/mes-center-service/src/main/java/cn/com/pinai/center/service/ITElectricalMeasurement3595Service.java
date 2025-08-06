package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.ElectricalMeasurement3595PageQueryReq;
import cn.com.pinai.center.bean.entity.TElectricalMeasurement3595;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;



/**
 * 3595电测数据Service接口
 * 
 * @author pinai
 * @date 2025-04-25
 */
public interface ITElectricalMeasurement3595Service extends IService<TElectricalMeasurement3595>
{
    /**
     * 查询3595电测数据列表
     *
     * @param tElectricalMeasurement3595 3595电测数据
     * @return 3595电测数据集合
     */
    Page<TElectricalMeasurement3595> selectTElectricalMeasurement3595List(ElectricalMeasurement3595PageQueryReq tElectricalMeasurement3595);
}
