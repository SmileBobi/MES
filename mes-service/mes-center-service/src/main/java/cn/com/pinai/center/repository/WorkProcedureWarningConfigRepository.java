package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningConfigDo;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningConfigEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;


public interface WorkProcedureWarningConfigRepository extends IService<WorkProcedureWarningConfigDo> {


    boolean insertWorkProcedureWarningConfig(WorkProcedureWarningConfigEntity workProcedureWarningConfigEntity);

    boolean updateWorkProcedureWarningConfig(WorkProcedureWarningConfigEntity workProcedureWarningConfigEntity);

    List<WorkProcedureWarningConfigEntity> queryAll();

}
