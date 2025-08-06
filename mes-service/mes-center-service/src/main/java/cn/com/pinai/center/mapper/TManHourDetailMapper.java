package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.entity.TManHourDetail;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 工时工序明细Mapper接口
 * 
 * @author pinai
 * @date 2024-08-22
 */
@Mapper
public interface TManHourDetailMapper extends BaseMapper<TManHourDetail>
{
    /**
     * 查询工时工序明细列表
     * 
     * @param tManHourDetail 工时工序明细
     * @return 工时工序明细集合
     */
    List<TManHourDetail> selectTManHourDetailList(TManHourDetail tManHourDetail);
}
