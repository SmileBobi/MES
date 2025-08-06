package cn.com.pinai.user.bean.api.resp;

import cn.com.pinai.core.bean.resp.Output;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 批处理信息
 *
 * @author pinai
 * @date 2021/12/31
 */
@Data
@ApiModel(value = "批量处理输出信息")
public class BatchHandleOutInfo extends Output {

    @ApiModelProperty(value = "操作类型")
    private String operationType;

    @ApiModelProperty(value = "总量")
    private Integer total;

    @ApiModelProperty(value = "失败数量")
    private Integer failCount;

    @ApiModelProperty(value = "成功数量")
    private Integer successCount;

    @ApiModelProperty(value = "结果信息")
    private List<HandleOutInfo> resultInfo;
}
