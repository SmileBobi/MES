package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.RegularHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "新增入参")
public class TcoGaugeAddReq extends CommonRequest {

    @ApiModelProperty(value = "治具编号")
    @NotBlank(message = "治具编号不能为空")
    @NotNull(message = "治具编号不能为空")
    private String gaugeCode;


    @ApiModelProperty(value = "治具名称")
    @NotBlank(message = "治具名称不能为空")
    @NotNull(message = "治具名称不能为空")
    private String gaugeName;


    @ApiModelProperty(value = "治具状态：1 正常 2 保养中 3 已达上限")
    private Integer gaugeStatus;


    @ApiModelProperty(value = "保养周期")
    @NotNull(message = "保养周期不能为空")
    private Long maintainCycle;


    @ApiModelProperty(value = "单据状态:已审核、未审核")
    private Integer status;


    @ApiModelProperty(value = "使用次数")
    private Long useCount;


    @ApiModelProperty(value = "备注")
    private String remark;

    @Override
    public void checkInput() {
        super.checkInput();
        Assert.isTrue(RegularHelper.checkNotNegtiveInteger(maintainCycle.toString()), ReportResponseCode.MAINTAIN_CYCLE_ERROR);
    }
}