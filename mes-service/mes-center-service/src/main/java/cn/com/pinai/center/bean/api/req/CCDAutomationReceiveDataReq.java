package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.api.entity.CCDAutomationImageDataEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel("自动化焊接线报工数据请求")
public class CCDAutomationReceiveDataReq extends CommonRequest {
    @ApiModelProperty(value = "报工类型", required = true)
    @NotBlank(message = "报工类型不能为空")
    private String reportType = "3514-1006";

    @ApiModelProperty(value = "治具编码")
    private String abrasivesCode;

    @ApiModelProperty(value = "总点位")
    @NotNull(message = "总点位不能为空")
    private Integer totalPoint;

    @ApiModelProperty(value = "设备编号")
    @NotNull(message = "设备编号不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "点位信息")
    private List<CCDAutomationImageDataEntity> pointData;

}
