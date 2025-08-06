package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.Date;
import java.util.List;

/**
 * TCO投料服务
 *
 * @author ljzhong
 * @date 2022/06/22
 */
public interface ShutdownCleanMaterialService {

    void add(ShutdownCleanMaterialEntity tcoFeedingEntity);

    void edit(ShutdownCleanMaterialEntity tcoFeedingEntity);

    boolean delete(String id);

    PageResult<ShutdownCleanMaterialEntity> pageQuery(ShutdownCleanMaterialQueryEntity shutdownCleanMaterialQueryEntity, PageQueryEntity pageQueryEntity);

    ShutdownCleanMaterialEntity getOneById(Integer id);

    List<ShutdownCleanMaterialEntity> listByDates(Date startDate, Date endDate, String productionLineId, String finishedProductMaterialCode, String shipmentItemNo);
}
