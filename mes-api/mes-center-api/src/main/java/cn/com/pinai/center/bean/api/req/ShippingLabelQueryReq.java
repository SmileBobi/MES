package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("pda出货标签追溯查询")
public class ShippingLabelQueryReq extends PageQueryRequest {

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

    @ApiModelProperty(value = "扫描人")
    private String createNickname;

    @ApiModelProperty(value = "扫描日期区间")
    private List<Date> createTimeInterval;

}
