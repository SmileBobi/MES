package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MachineTypeQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;


public interface MachineTypeServiceI {

    void add(MachineTypeEntity typeEntity);

    void edit(MachineTypeEntity entity);

    void delete(String machineTypeId);

    PageResult<MachineTypeEntity> pageQuery(MachineTypeQueryEntity entity, PageQueryEntity pageQueryEntity);

    List<MachineTypeEntity> allMachineType();

    MachineTypeEntity getEntityByMachineTypeName(String machineTypeName);

    List<MachineTypeEntity> listAvailable();
}
