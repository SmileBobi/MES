package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 生产异常统计
 *
 * @author pinai
 * @date 2021/12/22
 */
@Data
public class ProductionErrorCensusOutInfo{

    @ApiModelProperty("异常编码编码")
    private String errorCode;

    @ApiModelProperty("数量")
    private Integer num;
}
