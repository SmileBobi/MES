package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.WorkProcedureWarningStatisticsOutput;
import cn.com.pinai.center.bean.entity.WeldReworkEntity;
import cn.com.pinai.center.bean.entity.WeldReworkQueryEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningStatisticsEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningStatisticsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureWarningConfigOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureWarningStatisticsHomePageOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureWarningStatisticsOutInfo;

import java.util.List;


/**
 * @author junhe
 * @date 2024/05/23 9:34
 */
public interface WorkProcedureWarningStatisticsService {

    /**
     * 工序预警分页查询
     * @return
     */
    PageResult<WorkProcedureWarningStatisticsEntity> workProcedureWarningStatisticsQuery(WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity, PageQueryEntity
            pageQueryEntity);


    List<WorkProcedureWarningStatisticsEntity> queryList(WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity, PageQueryEntity
            pageQueryEntity);

    /**
     * 工序预警首页查询
     * @return
     */
    List<WorkProcedureWarningStatisticsHomePageOutInfo> queryStatistics();

    /**
     * 工序预警趋势图查询
     * @return
     */
    List<WorkProcedureWarningStatisticsHomePageOutInfo> queryStatisticsPicture(String dayFlag);


}
