package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;

/**
 * 添加设备异常
 *
 * @author pinai
 * @date 2021/12/21
 */
@Data
@ApiModel("添加设备异常")
public class EquipmentWarningAddReq {
    @ApiModelProperty("设备编号")
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;


    @ApiModelProperty("异常现象")
    @NotBlank(message = "异常现象不能为空")
    private String warningAppearance;

    @ApiModelProperty("异常原因")
    private String warningReason;

    @ApiModelProperty("解决方法")
    @NotBlank(message = "解决方法不能为空")
    private String warningSolution;

    @ApiModelProperty("异常时间")
    private Date warningTime;

}
