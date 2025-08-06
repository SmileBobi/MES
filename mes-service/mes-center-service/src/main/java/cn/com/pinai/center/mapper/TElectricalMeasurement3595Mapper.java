package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.api.req.ElectricalMeasurement3595PageQueryReq;
import cn.com.pinai.center.bean.entity.TElectricalMeasurement3595;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 3595电测数据Mapper接口
 * 
 * @author pinai
 * @date 2025-04-25
 */
@Mapper
public interface TElectricalMeasurement3595Mapper extends BaseMapper<TElectricalMeasurement3595>
{
    /**
     * 查询3595电测数据列表
     *
     * @param tElectricalMeasurement3595 3595电测数据
     * @return 3595电测数据集合
     */
    List<TElectricalMeasurement3595> selectTElectricalMeasurement3595List(ElectricalMeasurement3595PageQueryReq tElectricalMeasurement3595);
}
