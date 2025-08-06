package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.TcoFeedingPrintRecordDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;


public interface TcoFeedingPrintRecordMapper extends BaseMapper<TcoFeedingPrintRecordDO> {
    Integer getDeductionOfRemainingQuantityByFeedingId(@Param("feedingId")Integer feedingId, @Param("id")Integer id);

    Integer getResidueCountByFeedingId(@Param("feedingId")Integer feedingId);
}
