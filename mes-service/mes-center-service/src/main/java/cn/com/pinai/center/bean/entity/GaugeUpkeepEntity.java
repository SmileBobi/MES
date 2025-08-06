package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author pinai
 * @since 2022-04-27 15:17:08
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeUpkeepEntity extends ObjectEntity {

    private Integer id;

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 保养项内容
     */
    private String upkeepContent;

    /**
     * 当前开始保养时、治具使用次数
     */
    private Long useCount;

    /**
     * 创建时间
     */
    private Date startTime;

    /**
     * 更新时间
     */
    private Date endTime;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;
}