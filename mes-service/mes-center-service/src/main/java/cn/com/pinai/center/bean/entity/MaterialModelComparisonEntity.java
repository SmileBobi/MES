package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
public class MaterialModelComparisonEntity extends ObjectEntity {

    private Long id;
    /**
     * 物料编码
     */
    private String code;
    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer billState;
    /**
     * 物料名称
     */
    private String name;
    /**
     * TCO型号
     */
    private String model;
    /**
     * 条码长度限制
     */
    private Integer length;
    /**
     * 创建时间
     */
    protected Date createTime;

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
}
