package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 序列号喷码记录表
 * </p>
 *
 * @author ljzhong
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SerialNumberMarkingEntity extends ObjectEntity {


    private Long id;

    /**
     * 序列号
     */
    private String serialNumber;

    /**
     * 明码
     */
    private String plainCode;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 订单号
     */
    private String orderId;

    /**
     * 生产日期(类型有yyMMdd、yMMdd、ywwd)
     */
    private String productTime;

    /**
     * 生产线体班别
     */
    private String lineClass;

    /**
     * 状态(0:未生效，1：已生效)
     */
    private Integer status;

    /**
     * 状态描述
     */
    private String statusDesc;

    /**
     * 时间戳（仅用来排序）
     */
    private Long timeStamp;

    /**
     * 机种代码
     */
    private String machineTypeCode;

    /**
     * BusBar厂商代码
     */
    private String busBarCode;

    /**
     * Flex厂商代码
     */
    private String flexCode;

    /**
     * Tco厂商代码
     */
    private String tcoCode;

    /**
     * Rev信息
     */
    private String revInformation;

    /**
     * 流水号位数
     */
    private Integer serialNumberDigit;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String updateUser;

    /**
     * 获取明码和暗码
     *
     * @return
     */
    public String getFullSerialNumber() {
        return this.serialNumber + ";" + this.plainCode;
    }
}