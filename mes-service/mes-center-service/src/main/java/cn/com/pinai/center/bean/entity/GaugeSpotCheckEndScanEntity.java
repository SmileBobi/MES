package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author junhe
 * @since 2024-03-04 11:35:07
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeSpotCheckEndScanEntity extends ObjectEntity {

    /**
     * 工序code
     */
    private String workProcedureCode;

    /**
     * 机种编码
     */
    private String machineTypeId;

    /**
     * 点检类别 1-日点检  2-月点检
     */
    private Integer spotCheckType;

    /**
     * 点检记录
     */
    private List<GaugeSpotCheckRecordsEntity> gaugeSpotCheckRecords;

}