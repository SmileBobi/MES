package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ExaminationScopeEntity;
import cn.com.pinai.center.bean.entity.ExaminationScopeQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface ExaminationScopeRepository {

    boolean add(ExaminationScopeEntity entity);

    boolean edit(ExaminationScopeEntity entity);

    boolean delete(String id);

    PageResult<ExaminationScopeEntity> pageQuery(ExaminationScopeQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    ExaminationScopeEntity getScopeByScopeId(String scopeId);

    ExaminationScopeEntity getOneByScopeNameAndMachineTypeName(String scopeName, String machineTypeName);

    ExaminationScopeEntity ByScopeNameAndMachineTypeNameExcludeId(String scopeName, String machineTypeName, String scopeId);

    List<ExaminationScopeEntity> listAll();

    List<ExaminationScopeEntity> listAllByMachineTypeName(String machineTypeName);
}
