package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("C0015标签记录查询")
public class C0015LabelQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "标签类别(1：内箱：NX，2：外箱:WX)")
    private String labelType;

    @ApiModelProperty(value = "批次号")
    private String batchNumber;

    @ApiModelProperty(value = "厂内料号")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号")
    private String customMaterialNumber;

    @ApiModelProperty(value = "PO号")
    private String poNo;

    @ApiModelProperty(value = "生产日期区间")
    private List<Date> labelDateInterval;

    @ApiModelProperty(value = "打印人")
    private String createUserName;

    @ApiModelProperty(value = "打印日期区间")
    private List<Date> createTimeInterval;


}
