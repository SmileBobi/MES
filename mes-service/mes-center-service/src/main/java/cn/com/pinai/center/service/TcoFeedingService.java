package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.TcoFeedingAdForwardReq;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingConfirmEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * TCO投料服务
 *
 * @author ljzhong
 * @date 2022/06/22
 */
public interface TcoFeedingService {

    void add(TcoFeedingEntity tcoFeedingEntity);

    void edit(TcoFeedingEntity tcoFeedingEntity);

    boolean delete(String id);

    PageResult<TcoFeedingEntity> pageQuery(TcoFeedingQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    List<TcoFeedingEntity> getFeedingList(TcoFeedingQueryEntity queryEntity);

    boolean confirm(String id);

    boolean addPrintQuantity(Integer feedingId, Integer count);

    TcoFeedingEntity getOneById(Integer feedingId);

    void update(TcoFeedingEntity tcoFeedingEntity);

    TcoFeedingEntity getOneByConditions(String finishedProductMaterialCode, String materialCode, String productionLineId,String shipmentItemNo);

    void updateCount(TcoFeedingEntity oldFeedingEntity, TcoFeedingEntity newFeedingEntity);

    void deleteCount(TcoFeedingEntity feedingEntity, Integer count, TcoFeedingConfirmEntity lastEntity);

    List<TcoFeedingEntity> listByFinishedProductMaterialCode(String finishedProductMaterialCode);

    void forward(TcoFeedingAdForwardReq req);

    void updateDeductionOfRemainingQuantity(TcoFeedingEntity entity);

    /**
     * 更新摆tco数量
     * @param entity
     */
    void updateSwingTcoNum(TcoFeedingEntity entity);

    void updateSwingTco(ShutdownCleanMaterialEntity entity);

    void updateTcoNgCount(TcoFeedingEntity entity);
}
