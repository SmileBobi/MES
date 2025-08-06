package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ShiftsEntity;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Map;

public interface ShiftsRepository {

    List<Map<String, Object>> selectShiftsByYearAndMonth(int year, int month);

    void callGenerateShifts(int year, int month);

    boolean edit(ShiftsEntity entity);

    ShiftsEntity findByDate(LocalDate date, String shiftCategory);

    List<ShiftsEntity> listByDates(LocalDate startDate, LocalDate endDate, String shiftCategory);

    ShiftsEntity getOneByDateAndCategory(Date shiftDate, String shiftCategory);
}
