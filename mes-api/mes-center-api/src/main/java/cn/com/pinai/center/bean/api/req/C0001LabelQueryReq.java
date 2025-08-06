package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("C0001标签记录查询")
public class C0001LabelQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "标签类别(1：内箱：金属，2：内箱：金属+PI，3：外箱)")
    private String labelType;

    @ApiModelProperty(value = "partNo")
    private String partNo;

    @ApiModelProperty(value = "厂内料号")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号")
    private String customMaterialNumber;

    @ApiModelProperty(value = "标签日期区间")
    private List<Date> labelDateInterval;

    @ApiModelProperty(value = "投料人")
    private String createNickname;

    @ApiModelProperty(value = "打印日期区间")
    private List<Date> createTimeInterval;


}
