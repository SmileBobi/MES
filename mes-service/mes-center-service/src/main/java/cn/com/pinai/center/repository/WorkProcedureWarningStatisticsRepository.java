package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningStatisticsDo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;


public interface WorkProcedureWarningStatisticsRepository extends IService<WorkProcedureWarningStatisticsDo> {


    PageResult<WorkProcedureWarningStatisticsEntity> workProcedureWarningStatisticsPageQuery(WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity, PageQueryEntity pageQueryEntity);

    List<WorkProcedureWarningStatisticsEntity> queryList(WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity, PageQueryEntity pageQueryEntity);

    boolean insertWorkProcedureWarningStatistics(WorkProcedureWarningStatisticsEntity workProcedureWarningStatisticsEntity);

    List<WorkProcedureWarningStatisticsEntity> list(WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity);
}
