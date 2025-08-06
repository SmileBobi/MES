package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "物料箱号校验信息分页查询")
public class PackageMaterialCheckPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "订单编号")
    private String orderId;

    @ApiModelProperty(value = "厂内料号")
    private String materialCode;

    @ApiModelProperty(value = "客户编码")
    private String customId;

    @ApiModelProperty(value = "客户物料编码")
    private String customMaterialCode;

    @ApiModelProperty(value = "序列号")
    private String serialNumber;

    @ApiModelProperty(value = "内箱标签")
    private String innerBoxLabel;

    @ApiModelProperty(value = "外箱标签")
    private String outerBoxLabel;

    @ApiModelProperty(value = "验证结果")
    private String validationResult;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;

}
