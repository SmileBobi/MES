package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("C0002标签记录查询")
public class C0002LabelQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "标签类别(1：内箱,2：外箱)")
    private String labelType;

    @ApiModelProperty(value = "PKG.ID")
    private String pkgId;

    @ApiModelProperty(value = "厂内料号")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号")
    private String customMaterialNumber;

    @ApiModelProperty(value = "是否保税(1：是，2：否)")
    private String isBond;

    @ApiModelProperty(value = "标签日期区间")
    private List<Date> labelDateInterval;

    @ApiModelProperty(value = "投料人")
    private String createNickname;

    @ApiModelProperty(value = "打印日期区间")
    private List<Date> createTimeInterval;


}
