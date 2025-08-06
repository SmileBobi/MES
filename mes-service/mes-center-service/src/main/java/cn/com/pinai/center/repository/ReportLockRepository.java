package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ReportLockEntity;

import java.util.List;

/**
 * <p>
 * 物料工序报工表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
public interface ReportLockRepository {
    /**
     * 根据序列号锁定
     * @param reportLockEntities
     */
    void batchSaveReportLock(List<ReportLockEntity> reportLockEntities);

    void batchDelReportLock(List<String> materialProductionCodes);

    List<ReportLockEntity> getByMaterialCode(String materialProductionCode);

    void delReportLock(String materialProductionCode);
}