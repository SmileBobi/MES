package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.enums.ReportLockStateEnum;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("报工锁定请求")
public class ReportLockedReq extends CommonRequest{

    @ApiModelProperty(value = "物料工序报工ID")
    @NotNull
    @NotBlank
    private String reportId;

    @ApiModelProperty(value = "锁定状态")
    @NotNull
    private Integer reportLock;

    @Override
    public void checkInput() {
        super.checkInput();
        ReportLockStateEnum enumByState = ReportLockStateEnum.getEnumByState(this.reportLock);
        Assert.notNull(enumByState, ReportResponseCode.CCD_OPERATION_TYPE_ERROR, this.reportLock);
    }
}
