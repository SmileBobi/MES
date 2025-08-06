package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningDayStatisticsDo;
import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningStatisticsDo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;


public interface WorkProcedureWarningDayStatisticsRepository extends IService<WorkProcedureWarningDayStatisticsDo> {


    boolean insertWorkProcedureWarningDayStatistics(WorkProcedureWarningDayStatisticsEntity workProcedureWarningDayStatisticsEntity);

    List<WorkProcedureWarningDayStatisticsEntity> list(WorkProcedureWarningDayStatisticsQueryEntity workProcedureWarningDayStatisticsQueryEntity);

    boolean edit(WorkProcedureWarningDayStatisticsEntity workProcedureWarningDayStatisticsEntity);

    boolean delByID(Long id);
}
