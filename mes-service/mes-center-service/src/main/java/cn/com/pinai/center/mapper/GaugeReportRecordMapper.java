package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.GaugeReportRecordDO;
import cn.com.pinai.center.bean.entity.GaugeReportRecordEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author pinai
 * @since 2024-04-26 11:35:07
 */
public interface GaugeReportRecordMapper extends BaseMapper<GaugeReportRecordDO> {

    List<GaugeReportRecordEntity> getGaugeMaxDate();
}
