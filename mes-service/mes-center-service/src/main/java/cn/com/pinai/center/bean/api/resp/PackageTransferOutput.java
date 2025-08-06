package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "返回参数")
public class PackageTransferOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "单据编号")
    private String transferCode;

    @ApiModelProperty(value = "订单编号")
    private String orderId;

    @ApiModelProperty(value = "新箱号")
    private String newPackage;

    @ApiModelProperty(value = "旧箱号")
    private String oldPackage;

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    private String materialProductionCode;

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "新 物料编码 / 料号")
    private String newMaterialCode;

    @ApiModelProperty(value = "旧 物料编码 / 料号")
    private String oldMaterialCode;

    @ApiModelProperty(value = "状态:已审核、未审核")
    private Integer status;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

    @ApiModelProperty(value = "新箱号完成数量")
    private String accomplishQuantity;

    @ApiModelProperty(value = "新箱号的容量")
    private String packageCapacity;

    @ApiModelProperty(value = "创建人名称")
    private String createUserName;

    @ApiModelProperty(value = "修改人名称")
    private String updateUserName;

    @ApiModelProperty(value = "单据状态详情")
    private String statusDesc;

}