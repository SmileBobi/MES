package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * C0002标签记录
 */
@Data
public class C0002LabelOutInfo extends CommonOutput {

    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "标签类别(1：内箱,2：外箱)")
    private String labelType;

    @ApiModelProperty(value = "Leed Free From")
    private String leedFreeFrom;

    @ApiModelProperty(value = "To")
    private String destination;

    @ApiModelProperty(value = "PKG.ID")
    private String pkgId;

    @ApiModelProperty(value = "PURCHASE.PR.DER.OR")
    private String derOr;

    @ApiModelProperty(value = "厂内料号")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号")
    private String customMaterialNumber;

    @ApiModelProperty(value = "标签日期")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd", timezone = "GMT+8")
    private Date labelDate;

    @ApiModelProperty(value = "发货数量")
    private Integer deliveryQuantity;

    @ApiModelProperty(value = "整箱数量")
    private Integer packageQuantity;

    @ApiModelProperty(value = "内箱数量")
    private Integer innerBoxQuantity;

    @ApiModelProperty(value = "最小包装数量")
    private Integer minPackagingQuantity;

    @ApiModelProperty(value = "当前箱")
    private Integer currentPackage;

    @ApiModelProperty(value = "总箱数")
    private Integer totalBoxNumber;

    @ApiModelProperty(value = "是否保税(1：是，2：否)")
    private String isBond;

    @ApiModelProperty(value = "打印时间")
    private Date createTime;

    @ApiModelProperty(value = "打印人名称")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;

}
