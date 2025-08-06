package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.Date;
import java.util.List;

public interface ShutdownCleanMaterialRepository {

    void add(ShutdownCleanMaterialEntity shutdownCleanMaterialEntity);

    void edit(ShutdownCleanMaterialEntity shutdownCleanMaterialEntity);

    boolean delete(String id);

    PageResult<ShutdownCleanMaterialEntity> pageQuery(ShutdownCleanMaterialQueryEntity shutdownCleanMaterialQueryEntity, PageQueryEntity pageQueryEntity);

    List<ShutdownCleanMaterialEntity> list(ShutdownCleanMaterialQueryEntity shutdownCleanMaterialQueryEntity);

    ShutdownCleanMaterialEntity getOneById(Integer feedingId);

    List<ShutdownCleanMaterialEntity> listByDates(Date startDate, Date endDate, String productionLineId, String finishedProductMaterialCode, String shipmentItemNo);
}
