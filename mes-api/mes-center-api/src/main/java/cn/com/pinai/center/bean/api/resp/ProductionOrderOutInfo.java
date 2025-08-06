package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 车间输出信息
 *
 * @author pinai
 * @date 2021/12/22
 */
@Data
public class ProductionOrderOutInfo extends CommonOutput {

    @ApiModelProperty(value = "订单编号")
    private String orderId;

    @ApiModelProperty(value = "父订单编号")
    private String parentOrderId;

    @ApiModelProperty(value = "凭证日期")
    private Date certificateTime;

    @ApiModelProperty(value = "机种编码")
    private String machineTypeId;

    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;

    @ApiModelProperty(value = "材料编码")
    private String materialCode;

    @ApiModelProperty(value = "材料名称")
    private String materialName;

    @ApiModelProperty(value = "工作中心名称")
    private String workCenterName;

    @ApiModelProperty(value = "计划数量")
    private Integer plannedQuantity;

    @ApiModelProperty(value = "完成数量")
    private Integer accomplishQuantity;

    @ApiModelProperty(value = "单位")
    private String unit;

    @ApiModelProperty(value = "结案状态")
    private String closeStatus;

    @ApiModelProperty(value = "状态")
    private String status;

    @ApiModelProperty(value = "放宽量")
    private Integer relaxationQuantity;

    @ApiModelProperty(value = "订单类别(1-NPI；2-量产)")
    private String orderType;

    @ApiModelProperty(value = "订单类别描述")
    private String orderTypeDesc;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户")
    private String createUser;

    @ApiModelProperty("创建用户名称")
    private String createUserName;

    @ApiModelProperty("修改用户名称")
    private String updateUserName;
}
