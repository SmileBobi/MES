package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.bean.api.entity.ProcessConditionControlCheckDataEntity;
import cn.com.pinai.center.bean.api.entity.ProcessConditionControlExcelExportDataEntity;
import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "制程条件管制记录返参")
public class ProcessConditionControlRecordsOutInfo extends CommonOutput {

    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;

    @ApiModelProperty(value = "工序名称（管制内容）")
    private String workProcedureName;

    @ApiModelProperty(value = "站别")
    private String stationType;

    @ApiModelProperty(value = "校验员")
    private String verifier;

    @ApiModelProperty(value = "规格值（mm）")
    private BigDecimal specificationValue;

    @ApiModelProperty(value = "公差（mm）")
    private BigDecimal tolerance;

    @ApiModelProperty(value = "实测数值1")
    private String testData1;

    @ApiModelProperty(value = "实测数值2")
    private String testData2;

    @ApiModelProperty(value = "规格说明")
    private String description;

    @ApiModelProperty(value = "判定结果【1-OK;0-NG】")
    private Integer result;

    @ApiModelProperty(value = "最终判定结果【1-OK;0-NG】")
    private Integer finalResult;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

    @ApiModelProperty(value = "校验数据")
    private List<ProcessConditionControlCheckDataEntity> CheckDataEntities;

    @ApiModelProperty(value = "创建人昵称")
    private String createUserName;


    @ApiModelProperty(value = "导出校验数据")
    private List<ProcessConditionControlExcelExportDataEntity> exportDataEntities;

    /**
     * 校验时间
     */
    private Date checkTime;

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
}
