package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author junhe
 * @since 2024-03-05 11:35:07
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeReviewEntity extends ObjectEntity {


    private Integer id;


    @ApiModelProperty(value = "治具编号")
    private String gaugeCode;


    @ApiModelProperty(value = "治具名称")
    private String gaugeName;


    @ApiModelProperty(value = "审核类别：1、制造审核；2、品质审核；3、工程审核")
    private Integer reviewType;

    @ApiModelProperty(value = "审核状态:1、已审核;0、未审核")
    private Integer reviewStatus;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUserName;

}