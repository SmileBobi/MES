package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.LaserAutomationOtherArrayDataEntity;
import cn.com.pinai.center.bean.entity.LaserAutomationPointDataEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel(value = "3514焊接线激光焊接报工入参")
public class TfofLaserReportReq extends CommonRequest {

    @ApiModelProperty(value = "报工类型(填“1005”)", required = true)
    @NotBlank(message = "报工类型不能为空")
    private String reportType;

    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "治具编号", required = true)
    private String abrasivesCode;

    @ApiModelProperty(value = "点位信息")
    private List<LaserAutomationPointDataEntity> pointData;

    @ApiModelProperty(value = "总点位")
    @NotNull(message = "总点位不能为空")
    private Integer totalPoint;

    @ApiModelProperty(value = "其他参数信息（两个图层的数据）")
    private LaserAutomationOtherArrayDataEntity otherData;

}
