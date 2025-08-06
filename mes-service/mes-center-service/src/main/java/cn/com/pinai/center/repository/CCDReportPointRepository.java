package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.CCDReportPointDataQueryEntity;
import cn.com.pinai.center.bean.entity.LaserPointDataEntity;
import cn.com.pinai.center.bean.entity.TfofCCDPointDataEntity;

import java.util.List;

/**
 * 激光焊接点位信息数据操作层
 */
public interface CCDReportPointRepository {

    boolean add(TfofCCDPointDataEntity tfofCCDPointDataEntity);

    List<TfofCCDPointDataEntity> getPointsByTagAndCode(String materialProductionCode, String tag);

    /**
     * 根据序列号、点位查找
     * @param materialProductionCode
     * @param points
     * @return
     */
    List<TfofCCDPointDataEntity> getPointsByCode(String materialProductionCode, List<Integer> points);

    List<TfofCCDPointDataEntity> getPointsByMaterialProductionCode(String materialProductionCode);

    Long count(CCDReportPointDataQueryEntity ccdReportPointDataQueryEntity);

    Long getSizebyCode(String materialProductionCode);
}