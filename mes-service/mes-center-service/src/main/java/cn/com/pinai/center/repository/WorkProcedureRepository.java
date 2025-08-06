package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.WorkProcedureDo;
import cn.com.pinai.center.bean.entity.WorkProcedureEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureImportEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface WorkProcedureRepository extends IService<WorkProcedureDo> {

    PageResult<WorkProcedureEntity> workProcedurePageQuery(WorkProcedureQueryEntity workProcedureQueryEntity);

    WorkProcedureEntity getByName(String name);

    WorkProcedureEntity getByCode(String code);

    boolean insertWorkProcedure(WorkProcedureEntity workProcedureEntity);

    boolean updateWorkProcedure(WorkProcedureEntity workProcedureEntity);

    List<WorkProcedureEntity> workProcedureQueryAll();

    List<WorkProcedureEntity> workProcedureWarningQueryAll();

    WorkProcedureEntity getById(Long id);

    boolean delWorkProcedure(Long id);

    boolean edit(WorkProcedureImportEntity entity);

    boolean add(WorkProcedureImportEntity entity);

    List<WorkProcedureEntity> batchQueryEntity(List<String> produceNgYield);

    List<WorkProcedureEntity> queryByMaterialCode(String materialCode);
}
