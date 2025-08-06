package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.api.req.ManHourDetailAddReq;
import cn.com.pinai.center.bean.api.req.ManHourDetailAuditReq;
import cn.com.pinai.center.bean.entity.TManHour;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 工时计算Mapper接口
 * 
 * @author pinai
 * @date 2024-08-21
 */
@Mapper
public interface TManHourMapper extends BaseMapper<TManHour>
{
    /**
     * 查询工时计算列表
     * 
     * @param tManHour 工时计算
     * @return 工时计算集合
     */
    List<TManHour> selectTManHourList(TManHour tManHour);

    TManHour getMaxVersion(ManHourDetailAddReq manHourDetailAdd);

}
