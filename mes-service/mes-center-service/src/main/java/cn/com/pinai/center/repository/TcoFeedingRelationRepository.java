package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.TcoFeedingRelationEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingRelationQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface TcoFeedingRelationRepository {

    void add(TcoFeedingRelationEntity tcoFeedingEntity);

    void edit(TcoFeedingRelationEntity tcoFeedingEntity);

    boolean delete(String materialCode);

    PageResult<TcoFeedingRelationEntity> pageQuery(TcoFeedingRelationQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    TcoFeedingRelationEntity getEntityByMaterialCode(String materialCode);

    List<TcoFeedingRelationEntity> list(TcoFeedingRelationQueryEntity feedingQueryEntity);

    Integer getFeedingCount();
}
