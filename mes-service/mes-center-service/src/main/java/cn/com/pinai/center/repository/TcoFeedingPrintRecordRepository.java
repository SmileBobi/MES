package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface TcoFeedingPrintRecordRepository {

    void add(TcoFeedingPrintRecordEntity tcoFeedingEntity);

    void edit(TcoFeedingPrintRecordEntity tcoFeedingEntity);

    boolean delete(String id);

    PageResult<TcoFeedingPrintRecordEntity> pageQuery(TcoFeedingPrintRecordQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    TcoFeedingPrintRecordEntity getOne(String id);

    boolean incrementNumber(String id);

    TcoFeedingPrintRecordEntity getByQrCode(String qrCode);

    boolean increUseNum(Integer id, Integer residueNum);

    List<TcoFeedingPrintRecordEntity> getByFeedingId(Integer feedingId);

    void updateByFeedingId(TcoFeedingEntity feedingEntity, Integer feedingId);

    boolean updateSwingCount(TcoFeedingPrintRecordEntity entity);

    boolean updateNgCount(TcoFeedingPrintRecordEntity entity);
}
