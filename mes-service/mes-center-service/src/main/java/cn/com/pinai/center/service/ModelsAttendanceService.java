package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ModelsAttendanceEntity;
import cn.com.pinai.center.bean.entity.ModelsAttendanceQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* <p>
* 机种每日出勤表 服务类
* </p>
*
* @author linpl
* @since 2022-03-08 13:57:52
*/
public interface ModelsAttendanceService  {
    void add(ModelsAttendanceEntity modelsAttendanceEntity);

    void edit(ModelsAttendanceEntity modelsAttendanceEntity);

    PageResult<ModelsAttendanceEntity> pageQuery(ModelsAttendanceQueryEntity modelsAttendanceQueryEntity, PageQueryEntity
            pageQueryEntity);

    void delete(String attendanceId);

    void audit(String attendanceId);

    void cancelAudit(String attendanceId);

    ModelsAttendanceEntity detail(ModelsAttendanceQueryEntity modelsAttendanceQueryEntity);

}
