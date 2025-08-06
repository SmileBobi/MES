package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.CodeRepaintEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckRecordsEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel(description = "点检停止扫描入参")
public class GaugeSpotCheckEndScanReq extends CommonRequest {

    @ApiModelProperty(value = "点检类别 1-日点检  2-月点检")
    private Integer spotCheckType;

    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;

    @ApiModelProperty(value = "机种编码")
    private String machineTypeId;

    @ApiModelProperty(value = "点检记录")
    @NotNull(message = "点检记录不能为空")
    private List<GaugeSpotCheckRecordsEntity> gaugeSpotCheckRecords;

}