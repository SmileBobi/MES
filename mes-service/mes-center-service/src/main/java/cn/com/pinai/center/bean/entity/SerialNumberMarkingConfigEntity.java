package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 喷码配置表
 * </p>
 *
 * @author ljzhong
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SerialNumberMarkingConfigEntity extends ObjectEntity {


    private Long id;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 明码前缀
     */
    private String plainCodePre;

    /**
     * 类别：1--一行明码(固定英文+年月日)；2--两行明码(固定英文;年月日)；3--两行明码(YB+年;月日)
     */
    private String category;

    /**
     * 生产日期(类型有yyMMdd、yMMdd、ywwd)
     */
    private String productTime;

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