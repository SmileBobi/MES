package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TcoFeedingRelationEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingRelationQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * TCO料号型号关联服务
 *
 * @author ljzhong
 * @date 2022/09/29
 */
public interface TcoFeedingRelationService {

    void add(TcoFeedingRelationEntity tcoFeedingRelationEntity);

    void edit(TcoFeedingRelationEntity tcoFeedingRelationEntity);

    boolean delete(String materialCode);

    PageResult<TcoFeedingRelationEntity> pageQuery(TcoFeedingRelationQueryEntity tcoFeedingRelationQueryEntity, PageQueryEntity pageQueryEntity);

    List<TcoFeedingRelationEntity> getFeedingList(TcoFeedingRelationQueryEntity queryEntity);

    TcoFeedingRelationEntity getEntityByMaterialCode(String materialCode);

}
