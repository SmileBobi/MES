package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * C0001标签记录
 */
@Data
public class C0001LabelOutInfo extends CommonOutput {

    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "标签类别(1：内箱：金属，2：内箱：金属+PI，3：外箱)")
    private String labelType;

    @ApiModelProperty(value = "partNo")
    private String partNo;

    @ApiModelProperty(value = "from")
    private String origin;

    @ApiModelProperty(value = "to")
    private String destination;

    @ApiModelProperty(value = "厂内料号")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号")
    private String customMaterialNumber;

    @ApiModelProperty(value = "标签日期")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd", timezone = "GMT+8")
    private Date labelDate;

    @ApiModelProperty(value = "数量")
    private Integer quantity;

    @ApiModelProperty(value = "流水号")
    private String serialNumber;

    @ApiModelProperty(value = "打印时间")
    private Date createTime;

    @ApiModelProperty(value = "打印人名称")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;

}
