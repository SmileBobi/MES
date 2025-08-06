package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
* <p>
* 物料表
* </p>
*
* @author pinai
* @since 2024-01-17 15:21:09
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class CertificateEntity extends ObjectEntity {


    private Integer id;

    /**
     * 物料编码
     */
    private String code;

    /**
     * 物料名称
     */
    private String name;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer billState;

    /**
     * 工程部审核人
     */
    private String workProcessUser;

    /**
     * 工程部审核时间
     */
    private LocalDateTime workProcessTime;

    /**
     * 工程部审核单据状态：1. 已审核   2. 未审核
     */
    private Integer workBillState;

    /**
     * 品保部审核人
     */
    private String qaProcessUser;

    /**
     * 品保部审核时间
     */
    private LocalDateTime qaProcessTime;

    /**
     * 品保部审核单据状态：1. 已审核   2. 未审核
     */
    private Integer qaBillState;

    /**
     * 文件数
     */
    private Integer fileNum;

    /**
     * 审核时间
     */
    private LocalDateTime processTime;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUserName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "workProcessUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String workProcessUserName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "qaProcessUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String qaProcessUserName;
}