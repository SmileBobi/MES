package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningEmailDo;
import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningEmailEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningEmailQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;


public interface WorkProcedureWarningEmailRepository extends IService<WorkProcedureWarningEmailDo> {



    WorkProcedureWarningEmailEntity getByEmail(String emailUser);

    WorkProcedureWarningEmailEntity getByEmailAndType(String emailUser,String type);

    WorkProcedureWarningEmailEntity getByEmailAndTypeAndUser(String emailUser,String type,String user);

    WorkProcedureWarningEmailEntity getById(String id);

    boolean insertWorkProcedureWarningEmail(WorkProcedureWarningEmailEntity workProcedureWarningEmailEntity);

    boolean updateWorkProcedureWarningEmail(WorkProcedureWarningEmailEntity workProcedureWarningEmailEntity);

    boolean delete(String id);

    PageResult<WorkProcedureWarningEmailEntity> workProcedureWarningEmailPageQuery(WorkProcedureWarningEmailQueryEntity workProcedureWarningEmailQueryEntity);

    List<WorkProcedureWarningEmailEntity> queryAll();
}
