package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.TcoGaugeDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
public interface TcoGaugeMapper extends BaseMapper<TcoGaugeDO> {
    void increaseGaugeUseTimes(@Param("codeList") List<String> codeList, @Param("timesList") List<Integer> timesList);
}
