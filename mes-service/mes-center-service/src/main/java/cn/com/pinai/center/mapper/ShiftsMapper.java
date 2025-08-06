package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.ShiftsDO;
import cn.com.pinai.center.bean.entity.ShiftsEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface ShiftsMapper extends BaseMapper<ShiftsDO> {

    /**
     * 查询指定年份和月份的排班信息，以JSON格式返回
     *
     * @param year  年份
     * @param month 月份
     * @return 每天的排班信息，以JSON格式返回
     */
    List<Map<String, Object>> selectShiftsByYearAndMonth(@Param("year") int year, @Param("month") int month);

    /**
     * 根据起始时间和结束时间和排班类型、料号查询排班信息
     *
     * @param startDate
     * @param endDate
     * @param shiftCategory
     * @return
     */
    List<ShiftsEntity> listByDates(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate, @Param("shiftCategory") String shiftCategory);
}
