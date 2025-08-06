package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.WorkProcedureWarningConfigAddReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningConfigUpdateReq;
import cn.com.pinai.user.api.resp.WorkProcedureWarningConfigOutInfo;

import java.util.List;


/**
 * @author junhe
 * @date 2024/05/23 9:34
 */
public interface WorkProcedureWarningConfigService {

    /**
     * 新增预警配置信息
     * @param workProcedureWarningConfigAddReq
     * @return
     */
    WorkProcedureWarningConfigOutInfo addWorkProcedureWarningConfig(WorkProcedureWarningConfigAddReq workProcedureWarningConfigAddReq);

    /**
     * 预警配置信息编辑
     * @param WorkProcedureWarningConfigUpdateReq
     * @return
     */
    WorkProcedureWarningConfigOutInfo updateWorkProcedureWarningConfig(WorkProcedureWarningConfigUpdateReq WorkProcedureWarningConfigUpdateReq);

    List<WorkProcedureWarningConfigOutInfo> queryAll();


}
