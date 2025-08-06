package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;

import java.util.Date;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 *
 * </p>
 *
 * @author
 * @since 2022-01-11 20:06:35
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class EquipmentOperationEntity extends ObjectEntity {


    private Integer id;

    /**
     * 操作编号
     */
    private String operationId;

    /**
     * 设备编号
     */
    private String equipmentId;

    /**
     * 状态:已经绑定、解除绑定
     */
    private Integer status;

    private String createUserId;

    private String updateUserId;
}