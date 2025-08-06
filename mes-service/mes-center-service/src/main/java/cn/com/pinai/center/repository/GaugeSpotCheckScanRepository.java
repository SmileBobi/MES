package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeSpotCheckRecordsEntity;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author junhe
 * @since 2024-03-04 11:35:07
 */
public interface GaugeSpotCheckScanRepository {


    boolean batchAdd(List<GaugeSpotCheckRecordsEntity> gaugeSpotCheckRecords);

    List<GaugeSpotCheckRecordsEntity>  getLastGaugeSpotCheckByGaugeCode(String gaugeCode);

}