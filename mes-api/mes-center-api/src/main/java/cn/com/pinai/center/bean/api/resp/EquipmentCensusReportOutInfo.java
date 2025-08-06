package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "设备良率导出")
public class EquipmentCensusReportOutInfo extends CommonOutput {

    @ApiModelProperty(value = "设备编码")
    @ExcelProperty(value = "设备编码", index = 0)
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    @ExcelProperty(value = "设备名称", index = 1)
    private String name;

    @ApiModelProperty(value = "归属产线")
    @ExcelProperty(value = "归属产线", index = 2)
    private String productionLineName;

    @ApiModelProperty(value = "良率（%）")
    @ExcelProperty(value = "良率（%）", index = 3)
    private Double excellentRate;
}
