package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "扭力测试数据信息修改参数")
public class TorsionTestDataEditReq extends CommonRequest {

    private Long id;

    @ApiModelProperty(value = "物料编码 / 料号", required = true)
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "制造站别/工序", required = true)
    @NotBlank(message = "制造站别/工序不能为空")
    private String produce;

    @ApiModelProperty(value = "扭力标准", required = true)
    @NotBlank(message = "扭力标准不能为空")
    private String standard;

    @ApiModelProperty(value = "测试值", required = true)
    private Double testValue;
}
