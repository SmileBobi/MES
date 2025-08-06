package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
* <p>
* 固定资产表
* </p>
*
* @author pinai
* @since 2023-12-26 16:19:01
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class FixedAssetEntity extends ObjectEntity {


    private Long id;

    /**
     * 资产类别
     */
    private String type;

    /**
     * 标签号
     */
    private String tagNum;

    /**
     * 资产名称
     */
    private String name;

    /**
     * 描述
     */
    private String description;

    /**
     * 管理部门
     */
    private String department;

    /**
     * 启用时间
     */
    private LocalDate enableDate;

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

}