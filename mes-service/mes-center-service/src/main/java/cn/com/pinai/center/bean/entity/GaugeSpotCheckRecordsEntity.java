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
* 点检记录表
* </p>
*
* @author junhe
* @since 2024-03-12 14:42:55
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeSpotCheckRecordsEntity extends ObjectEntity {


    @ApiModelProperty(value = "治具编码")
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    private String gaugeName;

    @ApiModelProperty(value = "点检类别 1-日点检  2-月点检")
    private Integer spotCheckType;

    @ApiModelProperty(value = "点检类别 1-OK  0-NG")
    private Integer spotCheckResult;

    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;

    @ApiModelProperty(value = "工序名称")
    private String workProcedureName;

    @ApiModelProperty(value = "机种编码")
    private String machineTypeId;

    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;

    @ApiModelProperty(value = "异常原因")
    private String reason;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUserName;

}