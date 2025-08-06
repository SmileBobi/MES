package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.TcoInsideFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoInsideFeedingQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface TcoInsideFeedingRepository {

    void add(TcoInsideFeedingEntity tcoFeddingEntity);

    void edit(TcoInsideFeedingEntity tcoFeddingEntity);

    boolean delete(String id);

    PageResult<TcoInsideFeedingEntity> pageQuery(TcoInsideFeedingQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    TcoInsideFeedingEntity getEntityByMaterialCode(String materialCode);

    List<TcoInsideFeedingEntity> list(TcoInsideFeedingQueryEntity feedingQueryEntity);

    Integer getFeedingCount();

    boolean confirm(String id);

    TcoInsideFeedingEntity getOne(String id);
}
