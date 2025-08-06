package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
* <p>
* 设备异常表
* </p>
*
* @author pinai
* @since 2022-09-14 14:42:55
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class EquipmentWarningEntity extends ObjectEntity {


    private Long id;

    /**
     * 设备编号
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 异常类型
     */
    private Integer warningType;

    /**
     * 异常编码
     */
    private String warningCode;

    /**
     * 异常现象
     */
    private String warningAppearance;

    /**
     * 异常原因
     */
    private String warningReason;

    /**
     * 解决方式
     */
    private String warningSolution;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUser;

    /**
     * 请求参数
     */
    private String requestData;

    /**
     * 返回结果
     */
    private String responseData;

    /**
     * 异常描述
     */
    private String errorMessage;

    /**
     * 异常时间
     */
    private Date warningTime;

}