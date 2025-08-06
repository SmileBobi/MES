package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ModelsAttendanceEntity;
import cn.com.pinai.center.bean.entity.ModelsAttendanceQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 机种每日出勤表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-03-08 13:57:52
 */
public interface ModelsAttendanceRepository {

    boolean add(ModelsAttendanceEntity modelsAttendanceEntity);

    boolean edit(ModelsAttendanceEntity modelsAttendanceEntity);

    PageResult<ModelsAttendanceEntity> pageQuery(ModelsAttendanceQueryEntity modelsAttendanceQueryEntity, PageQueryEntity pageQueryEntity);

    List<ModelsAttendanceEntity> list(ModelsAttendanceQueryEntity modelsAttendanceQueryEntity);

    ModelsAttendanceEntity getOne(LocalDate attendanceTime, String machineTypeId, String shift);

    ModelsAttendanceEntity getOne(String attendanceId);

    boolean delete(String attendanceId);

    boolean audit(String attendanceId);

    boolean cancelAudit(String attendanceId);

    ModelsAttendanceEntity detail(ModelsAttendanceQueryEntity modelsAttendanceQueryEntity);

}