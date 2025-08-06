package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("C0001标签记录")
public class C0001LabelAddReq extends CommonRequest {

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

    @ApiModelProperty(value = "打印份数")
    private Integer printNumber;

}
