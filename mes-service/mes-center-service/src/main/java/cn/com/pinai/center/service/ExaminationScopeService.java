package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ExaminationScopeEntity;
import cn.com.pinai.center.bean.entity.ExaminationScopeQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface ExaminationScopeService {

    boolean add(ExaminationScopeEntity entity);

    boolean edit(ExaminationScopeEntity entity);

    boolean delete(String id);

    PageResult<ExaminationScopeEntity> pageQuery(ExaminationScopeQueryEntity queryEntity, PageQueryEntity pageQuery);

    List<ExaminationScopeEntity> listAll();

    List<ExaminationScopeEntity> listAllByMachineTypeName(String machineTypeName);
}
