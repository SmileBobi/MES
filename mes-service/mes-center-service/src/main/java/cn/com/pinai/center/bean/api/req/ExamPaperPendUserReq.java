
package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷分发参数
 */

@Data
@ApiModel(value = "试卷分发参数")
public class ExamPaperPendUserReq {

    @ApiModelProperty(value = "试卷编码", required = true)
    @NotBlank(message = "试卷编码不能为空")
    private String paperId;

    @ApiModelProperty(value = "员工ID集合", required = true)
    @NotNull(message = "员工ID集合不能为空")
    private List<String> userIds;

}
