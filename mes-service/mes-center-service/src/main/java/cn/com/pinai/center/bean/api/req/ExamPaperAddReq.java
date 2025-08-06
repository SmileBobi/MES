
package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.ExamPaperConfigurationEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷新增参数
 */

@Data
@ApiModel(value = "试卷新增参数")
public class ExamPaperAddReq extends CommonRequest {

    @ApiModelProperty(value = "试卷名称", required = true)
    @NotBlank(message = "试卷名称不能为空")
    private String paperName;

    @ApiModelProperty(value = "答题时长（分钟）", required = true)
    @NotNull(message = "答题时长不能为空")
    private Integer examDuration;

    @ApiModelProperty(value = "试题配置", required = true)
    @NotNull(message = "试题配置不能为空")
    private List<ExamPaperConfigurationEntity> paperConfigurations;

}
