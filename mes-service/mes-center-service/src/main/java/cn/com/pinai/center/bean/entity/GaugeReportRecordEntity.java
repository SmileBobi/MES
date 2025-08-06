package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 治具报工记录
 * </p>
 *
 * @author pinai
 * @since 2024-04-26 11:35:07
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeReportRecordEntity extends ObjectEntity {


    private Integer id;

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 治具名称
     */
    private String gaugeName;

    /**
     * 治/模具类别：1 治具、2 模具
     */
    private String category;

    /**
     * 报工次数
     */
    private Long reportCount;

    /**
     * 总使用次数
     */
    private Long useCount;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUserName;

    private String categoryDesc;

}