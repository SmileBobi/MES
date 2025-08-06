package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MachineTypeQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface MachineTypeRepository {
    void add(MachineTypeEntity typeEntity);

    void edit(MachineTypeEntity entity);

    boolean delete(String machineTypeId);

    PageResult<MachineTypeEntity> pageQuery(MachineTypeQueryEntity entity, PageQueryEntity pageQueryEntity);

    List<MachineTypeEntity> allMachineType();

    Boolean getEntityByWorkshopId(String workshopId);

    MachineTypeEntity getEntityByMachineTypeId(String machineTypeId);

    MachineTypeEntity getEntityByMachineTypeName(String machineTypeId);

    boolean editStatus(String machineTypeId, Integer status);

    boolean review(String identifyingId);

    boolean againstReview(String identifyingId);

    List<MachineTypeEntity> list(MachineTypeQueryEntity machineTypeQueryEntity);

    MachineTypeEntity getOneById(String machineTypeId);
}
