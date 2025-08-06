package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 设备不良趋势输出信息
 *
 * @author pinai
 * @date 2021/12/22
 */
@Data
public class EquipmentNgTrendOutInfo extends CommonOutput {

    @ApiModelProperty("设备编码")
    private String equipmentId;

    @ApiModelProperty("设备名称")
    private String equipmentName;

    @ApiModelProperty("设备不良趋势")
    private int[] data;

}
