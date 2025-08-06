package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TcoInsideFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoInsideFeedingQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * TCO投料服务
 *
 * @author ljzhong
 * @date 2022/06/22
 */
public interface TcoInsideFeedingService {

    void add(TcoInsideFeedingEntity tcoFeedingEntity);

    void edit(TcoInsideFeedingEntity tcoFeedingEntity);

    boolean delete(String id);

    PageResult<TcoInsideFeedingEntity> pageQuery(TcoInsideFeedingQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    List<TcoInsideFeedingEntity> getFeedingList(TcoInsideFeedingQueryEntity queryEntity);

    boolean confirm(String id);
}
