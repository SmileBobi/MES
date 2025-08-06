package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TcoFeedingConfirmEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingConfirmQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * TCO投料服务
 *
 * @author ljzhong
 * @date 2022/06/22
 */
public interface TcoFeedingConfirmService {

    void add(TcoFeedingConfirmEntity tcoFeedingEntity);

    boolean delete(String id);

    PageResult<TcoFeedingConfirmEntity> pageQuery(TcoFeedingConfirmQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    List<TcoFeedingConfirmEntity> getFeedingList(TcoFeedingConfirmQueryEntity queryEntity);

    boolean confirm(String id);

    boolean addPrintQuantity(Integer feedingId, Integer count);

    TcoFeedingConfirmEntity getOneById(Integer feedingId);

    /**
     * 根据feedingId查找最新的一条数据
     * @param feedingId
     * @return
     */
    TcoFeedingConfirmEntity getLastByFeedingId(Integer feedingId);

    TcoFeedingConfirmEntity getOneByCondition(String productionLineId, String finishedProductMaterialCode, String shipmentItemNo);
}
