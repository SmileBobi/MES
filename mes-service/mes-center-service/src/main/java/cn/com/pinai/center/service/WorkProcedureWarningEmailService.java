package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureWarningEmailOutInfo;


/**
 * @author junhe
 * @date 2024/05/23 9:34
 */
public interface WorkProcedureWarningEmailService {

    /**
     * 新增预警邮箱
     * @param workProcedureWarningEmailAddReq
     * @return
     */
    WorkProcedureWarningEmailOutInfo addWorkProcedureWarningEmail(WorkProcedureWarningEmailAddReq workProcedureWarningEmailAddReq);

    /**
     * 预警邮箱编辑
     * @param WorkProcedureWarningEmailUpdateReq
     * @return
     */
    WorkProcedureWarningEmailOutInfo updateWorkProcedureWarningEmail(WorkProcedureWarningEmailUpdateReq WorkProcedureWarningEmailUpdateReq);

    void delete(String id);

    /**
     * 预警邮箱分页查询
     * @param workProcedureWarningEmailQueryReq
     * @return
     */
    PageResult<WorkProcedureWarningEmailOutInfo> workProcedureWarningEmailQuery(WorkProcedureWarningEmailQueryReq workProcedureWarningEmailQueryReq);

}
