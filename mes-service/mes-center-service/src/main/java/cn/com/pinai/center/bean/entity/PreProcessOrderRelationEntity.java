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
* cu标签
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class PreProcessOrderRelationEntity extends ObjectEntity {


    private Long id;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 前制程订单ID
     */
    private String preProcessOrderId;

    /**
     * cu1标签
     */
    private String cu1;

    /**
     * cu2标签
     */
    private String cu2;

    /**
     * cu3标签
     */
    private String cu3;

    /**
     * cu4标签
     */
    private String cu4;

    /**
     * cu5标签
     */
    private String cu5;

    /**
     * cu6标签
     */
    private String cu6;

    /**
     * cu7标签
     */
    private String cu7;


    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUser;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUser;


}