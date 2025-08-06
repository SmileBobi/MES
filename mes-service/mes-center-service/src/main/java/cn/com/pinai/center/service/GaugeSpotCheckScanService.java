package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author junhe
 * @since 2022-03-04 11:35:07
 */
public interface GaugeSpotCheckScanService {

    List<String> dayScan(GaugeSpotCheckScanEntity gaugeSpotCheckScanEntity);

    List<String> monthScan(GaugeSpotCheckScanEntity gaugeSpotCheckScanEntity);

    void endScan(GaugeSpotCheckEndScanEntity gaugeSpotCheckEndScanEntity);

    List<GaugeSpotCheckRecordsEntity> getLastGaugeSpotCheckByGaugeCode(String gaugeCode);

}
