package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.ReportLockDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 报工锁定表 Mapper 接口
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
public interface ReportLockMapper extends BaseMapper<ReportLockDO> {

    int deleteByCodes(@Param("materialCodes") List<String> materialCodes);

}
