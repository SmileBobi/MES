package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 工序产量趋势输出信息
 *
 * @author pinai
 * @date 2021/12/22
 */
@Data
public class ProcedureYieldOutInfo extends CommonOutput {

    @ApiModelProperty("工序编码")
    private String procedureCode;

    @ApiModelProperty("工序名称")
    private String procedureName;

    @ApiModelProperty("工序产量趋势")
    private int[] data;

}
