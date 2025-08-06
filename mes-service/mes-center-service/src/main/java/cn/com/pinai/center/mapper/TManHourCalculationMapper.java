package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.TManHourCalculation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 工时人力计算Mapper接口
 * 
 * @author pinai
 * @date 2024-08-27
 */
@Mapper
public interface TManHourCalculationMapper extends BaseMapper<TManHourCalculation>
{
    /**
     * 查询工时人力计算列表
     * 
     * @param tManHourCalculation 工时人力计算
     * @return 工时人力计算集合
     */
    List<TManHourCalculation> selectTManHourCalculationList(TManHourCalculation tManHourCalculation);
}
