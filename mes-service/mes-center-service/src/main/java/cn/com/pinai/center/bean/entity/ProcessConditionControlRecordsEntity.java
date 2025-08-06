package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.bean.api.entity.ProcessConditionControlCheckDataEntity;
import cn.com.pinai.center.bean.api.entity.ProcessConditionControlExcelExportDataEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
* <p>
* 制程条件管制
* </p>
*
* @author pinai
* @since 2024-06-12 10:59:07
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ProcessConditionControlRecordsEntity extends ObjectEntity {


    private Integer id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 工序code
     */
    private String workProcedureCode;

    /**
     * 工序名称（管制内容）
     */
    private String workProcedureName;

    /**
     * 站别
     */
    private String stationType;

    /**
     * 校验员
     */
    private String verifier;

    /**
     * 规格值（mm）
     */
    private BigDecimal specificationValue;

    /**
     * 公差（mm）
     */
    private BigDecimal tolerance;

    /**
     * 实测数值1
     */
    private String testData1;

    /**
     * 实测数值2
     */
    private String testData2;

    /**
     * 规格说明
     */
    private String description;

    /**
     * 判定结果【1-OK;0-NG】
     */
    private Integer result;

    /**
     * 最终判定结果【1-OK;0-NG】
     */
    private Integer finalResult;

    /**
     * 校验时间
     */
    private Date checkTime;

    @ApiModelProperty(value = "校验数据")
    private List<ProcessConditionControlCheckDataEntity> CheckDataEntities;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;

    @ApiModelProperty(value = "导出校验数据")
    private List<ProcessConditionControlExcelExportDataEntity> exportDataEntities;

    /**
     * 校验时间1
     */
    private String checkTime1;

    /**
     * 校验时间2
     */
    private String checkTime2;

    /**
     * 校验时间3
     */
    private String checkTime3;

    /**
     * 校验时间4
     */
    private String checkTime4;

    /**
     * 校验时间5
     */
    private String checkTime5;

    /**
     * 添加测试时间
     * @param type
     * @param checkTime
     */
    public void setCheckTime(Integer type, Date checkTime) {
        SimpleDateFormat format = new SimpleDateFormat("HH:mm");
        String time = format.format(checkTime);
        switch (type) {
            case 0:
                this.checkTime1 = time;
                break;
            case 1:
                this.checkTime2 = time;
                break;
            case 2:
                this.checkTime3 = time;
                break;
            case 3:
                this.checkTime4 = time;
                break;
            case 4:
                this.checkTime5 = time;
                break;
            default:
                break;
        }
    }
}