package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author linpl
 * @since 2022-01-15 10:50:23
 */
public interface CCDReportPointService {

    boolean add(TfofCCDPointDataEntity tfofCCDPointDataEntity);

    /**
     * 根据序列号、摆放位置查找
     * @param materialProductionCode
     * @param tag
     * @return
     */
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
