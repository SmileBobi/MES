package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.api.resp.PreProcessOrderRelationOutput;
import cn.com.pinai.center.bean.dataobject.PreProcessOrderRelationDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * cu标签 Mapper 接口
 * </p>
 *
 * @author pinai
 * @since 2024-07-18 14:16:38
 */
public interface PreProcessOrderRelationMapper extends BaseMapper<PreProcessOrderRelationDO> {

    List<PreProcessOrderRelationOutput> listByOrderIds(@Param("orderIds") List<String> orderIds);
}
