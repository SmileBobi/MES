package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.TcoFeedingConfirmEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingConfirmQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface TcoFeedingConfirmRepository {

    void add(TcoFeedingConfirmEntity tcoFeddingEntity);

    void edit(TcoFeedingConfirmEntity tcoFeddingEntity);

    boolean delete(String id);

    PageResult<TcoFeedingConfirmEntity> pageQuery(TcoFeedingConfirmQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    TcoFeedingConfirmEntity getEntityByMaterialCode(String materialCode);

    List<TcoFeedingConfirmEntity> list(TcoFeedingConfirmQueryEntity feedingQueryEntity);

    Integer getFeedingCount();

    boolean confirm(String id);

    TcoFeedingConfirmEntity getOne(String id);

    boolean addPrintQuantity(Integer feedingId, Integer count);

    TcoFeedingConfirmEntity getOneById(Integer feedingId);

    TcoFeedingConfirmEntity getLastByFeedingId(Integer feedingId);

    TcoFeedingConfirmEntity getOneByCondition(String productionLineId, String finishedProductMaterialCode, String shipmentItemNo);
}
