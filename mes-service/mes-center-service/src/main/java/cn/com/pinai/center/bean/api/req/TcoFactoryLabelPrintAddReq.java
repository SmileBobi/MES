package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
@ApiModel("TCO厂内标签")
public class TcoFactoryLabelPrintAddReq extends CommonRequest {

    @ApiModelProperty(value = "厂内料号")
    private String factoryMaterialCode;

    @ApiModelProperty(value = "机种")
    private String machineType;

    @ApiModelProperty(value = "数量")
    private Integer count;

    @ApiModelProperty(value = "线别")
    private String productionLine;

    @ApiModelProperty(value = "全检")
    private String fullInspection;

    @ApiModelProperty(value = "目检")
    private String visualInspection;

    @ApiModelProperty(value = "班次")
    private String classes;

    @ApiModelProperty(value = "GNG")
    private String gng;

    @ApiModelProperty(value = "打印时间")
    private LocalDate printTime;

    @ApiModelProperty(value = "包装箱号")
    private String packageCode;

    @ApiModelProperty(value = "设备编码")
    private String equipmentId;

    @ApiModelProperty(value = "DC")
    private String dc;

}
