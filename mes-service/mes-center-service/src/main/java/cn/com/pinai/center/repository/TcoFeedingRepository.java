package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.TcoFeedingConfirmEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface TcoFeedingRepository {

    void add(TcoFeedingEntity tcoFeddingEntity);

    void edit(TcoFeedingEntity tcoFeddingEntity);

    boolean delete(String id);

    PageResult<TcoFeedingEntity> pageQuery(TcoFeedingQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    TcoFeedingEntity getEntity(String materialCode, String finishedProductMaterialCode, String productionLineId);

    List<TcoFeedingEntity> list(TcoFeedingQueryEntity feedingQueryEntity);

    Integer getFeedingCount();

    boolean confirm(String id);

    TcoFeedingEntity getOne(String id);

    boolean addPrintQuantity(Integer feedingId, Integer count);

    TcoFeedingEntity getOneById(Integer feedingId);

    TcoFeedingEntity getOneByConditions(String finishedProductMaterialCode, String materialCode, String productionLineId, String shipmentItemNo);

    void updateCount(TcoFeedingEntity oldFeedingEntity, TcoFeedingEntity newFeedingEntity);

    void deleteCount(TcoFeedingEntity feedingEntity, Integer count, TcoFeedingConfirmEntity lastEntity);

    boolean increUseNum(Integer id, int i);

    TcoFeedingEntity getOneByCondition(String productionLineId, String finishedProductMaterialCode, String shipmentItemNo);

    List<TcoFeedingEntity> listByFinishedProductMaterialCode(String finishedProductMaterialCode);

    void updateForwardCount(TcoFeedingEntity oldFeedingEntity, TcoFeedingEntity newFeedingEntity);

    void updateDeductionOfRemainingQuantity(TcoFeedingEntity entity);

    void updateSwingTcoNum(TcoFeedingEntity entity);

    void updateTcoNgCount(TcoFeedingEntity entity);

    TcoFeedingEntity getOneLatest(String finishedProductMaterialCode, String shipmentItemNo, String productionLineId);

    void updateSwingTco(TcoFeedingEntity feedingEntity);

    List<TcoFeedingEntity> getListByOrderId(String orderId);
}
