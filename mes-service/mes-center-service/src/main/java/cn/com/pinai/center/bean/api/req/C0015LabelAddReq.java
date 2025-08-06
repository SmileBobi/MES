package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("C0015标签记录")
public class C0015LabelAddReq extends CommonRequest {

    @ApiModelProperty(value = "标签类别(1：内箱：NX，2：外箱：WX)")
    private String labelType;

    @ApiModelProperty(value = "供应商代码")
    private String supplierCode;

    @ApiModelProperty(value = "厂内料号")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号")
    private String customMaterialNumber;

    @ApiModelProperty(value = "MPN")
    private String mpn;

    @ApiModelProperty(value = "PO号")
    private String poNo;

    @ApiModelProperty(value = "批次号")
    private String batchNumber;

    @ApiModelProperty(value = "包装数量")
    private Integer packagingQuantity;

    @ApiModelProperty(value = "标签日期，生产日期")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd", timezone = "GMT+8")
    private Date labelDate;

    @ApiModelProperty(value = "打印份数")
    private Integer printNumber;

}
