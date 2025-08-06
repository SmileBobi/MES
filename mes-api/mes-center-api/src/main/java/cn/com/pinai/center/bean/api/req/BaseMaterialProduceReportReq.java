package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Getter
@Setter
public abstract class BaseMaterialProduceReportReq extends CommonRequest {

    @ApiModelProperty(value = "物料产品编码/产品序列号", required = true)
    @NotBlank(message = "产品序列号不能为空")
    private String materialProductionCode;

    @ApiModelProperty(value = "设备ID", required = true)
    @NotBlank(message = "设备编码不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "报工结果", required = true)
    private Integer result;

    @ApiModelProperty(value = "报工类型", required = true)
    private String reportType;

    @ApiModelProperty(value = "操作人", required = true)
    private String operationUser;

    @ApiModelProperty(value = "操作时间", required = true)
    private Date operationTime;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.nonNull(OkNgEnum.getEnumByCode(this.getResult()), "报工结果错误");
    }
}
