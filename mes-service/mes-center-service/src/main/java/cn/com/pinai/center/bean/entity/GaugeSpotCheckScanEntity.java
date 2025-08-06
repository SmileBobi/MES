package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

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
public class GaugeSpotCheckScanEntity extends ObjectEntity {
    /**
     * 治具编码
     */
    private String gaugeCode;

    /**
     * 治具名称
     */
    private String gaugeName;

    /**
     * 工序编码
     */
    private String workProcedureCode;

    /**
     * 工序名称
     */
    private String workProcedureName;

    /**
     * 机种编码
     */
    private String machineTypeId;

    /**
     * 机种名称
     */
    private String machineTypeName;



}