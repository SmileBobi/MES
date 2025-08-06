package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.WorkProcedureAddReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureHandleReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureUpdateReq;
import cn.com.pinai.center.bean.entity.WorkProcedureEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureImportEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;

import java.util.List;

/**
 * @author sw
 * @date 2021/12/24 9:34
 */
public interface WorkProcedureServicel {

    /**
     * 工序分页查询
     * @param workProcedureQueryReq
     * @return
     */
    PageResult<WorkProcedureOutInfo> workProcedureQuery(WorkProcedureQueryReq workProcedureQueryReq);

    /**
     * 查询所有工序
     * @return
     */
    List<WorkProcedureOutInfo> workProcedureQueryAll();

    /**
     * 查询所有预警工序
     * @return
     */
    List<WorkProcedureOutInfo> workProcedureWarningQueryAll();

    /**
     * 工序新增
     * @param workProcedureAddReq
     * @return
     */
    WorkProcedureOutInfo addWorkProcedure(WorkProcedureAddReq workProcedureAddReq);

    /**
     * 工序编辑
     * @param workProcedureUpdateReq
     * @return
     */
    WorkProcedureOutInfo updateWorkProcedure(WorkProcedureUpdateReq workProcedureUpdateReq);

    /**
     * 处理
     * @param workProcedureHandleReq
     * @return
     */
    HandleResultOutInfo handleWorkProcedure(WorkProcedureHandleReq workProcedureHandleReq);

    /**
     * excel导入
     * @param entity
     * @return
     */
    Response importSave(WorkProcedureImportEntity entity);

    WorkProcedureEntity detail(String procedureCode);

    List<WorkProcedureOutInfo> queryByMaterialCode(String materialCode);
}
