package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 设备产出明细输出信息
 *
 * @author pinai
 * @date 2021/12/22
 */
@Data
public class EquipmentOutputDetailsOutInfo extends CommonOutput {

    @ApiModelProperty("班次")
    private String shift;

    @ApiModelProperty("设备编码")
    private String equipmentId;

    @ApiModelProperty("设备名称")
    private String equipmentName;

    @ApiModelProperty("OK")
    private Integer OK;

    @ApiModelProperty("NG")
    private Integer NG;

    @ApiModelProperty("不良率")
    private Integer badRate;
}
