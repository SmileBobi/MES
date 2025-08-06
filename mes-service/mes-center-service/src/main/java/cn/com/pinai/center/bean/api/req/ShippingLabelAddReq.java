package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("pda出货标签追溯")
public class ShippingLabelAddReq extends CommonRequest {

    @ApiModelProperty(value = "客户id")
    private String customId;

    @ApiModelProperty(value = "厂内标签编码")
    private String factoryCode;

    @ApiModelProperty(value = "客户标签编码")
    private String customCode;

    @ApiModelProperty(value = "客户料号")
    private String customMaterialCode;

    @ApiModelProperty(value = "客户批次号")
    private String customBatchCode;

    @ApiModelProperty(value = "卷盘号")
    private String reelCode;

    @ApiModelProperty(value = "类型（0-箱子;1-卷盘）")
    private String type;

    @ApiModelProperty(value = "物料编码")
    private String materialCode;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

    @ApiModelProperty(value = "总发货量")
    private Integer total;

    @ApiModelProperty(value = "已发货量")
    private Integer accomplishQuantity;


}
