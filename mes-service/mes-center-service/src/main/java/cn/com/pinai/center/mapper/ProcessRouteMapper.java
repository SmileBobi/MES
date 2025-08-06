package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.ProcessRouteDO;
import cn.com.pinai.center.bean.entity.ProcessRouteDetailsEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author
 * @since 2022-01-04 10:46:23
 */
public interface ProcessRouteMapper extends BaseMapper<ProcessRouteDO> {


    /**
     * 获取工艺路线详细信息
     *
     * @param materialCode 过程代码
     * @return {@link List<ProcessRouteDetailsEntity>}
     */
    ProcessRouteDetailsEntity getProcessRouteDetails(String materialCode);

}
