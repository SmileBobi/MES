package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * TCO投料服务
 *
 * @author ljzhong
 * @date 2022/06/22
 */
public interface TcoFeedingPrintRecordService {

    void add(TcoFeedingPrintRecordEntity tcoFeedingEntity);

    void edit(TcoFeedingPrintRecordEntity tcoFeedingEntity);

    boolean delete(String id);

    PageResult<TcoFeedingPrintRecordEntity> pageQuery(TcoFeedingPrintRecordQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    TcoFeedingPrintRecordEntity getOne(String id);

    boolean incrementNumber(String id);

    Integer getDeductionOfRemainingQuantityByFeedingId(Integer feedingId, Integer id);

    Integer getResidueCountByFeedingId(Integer feedingId);

    void updateByFeedingId(TcoFeedingEntity feedingEntity, Integer feedingId);

    TcoFeedingPrintRecordEntity getByQrCode(String qrCode);

    /**
     * 更新摆放数量
     * @param entity
     * @return
     */
    boolean updateSwingCount(TcoFeedingPrintRecordEntity entity);

    /**
     * 更新NG数量
     * @param entity
     * @return
     */
    boolean updateNgCount(TcoFeedingPrintRecordEntity entity);
}
