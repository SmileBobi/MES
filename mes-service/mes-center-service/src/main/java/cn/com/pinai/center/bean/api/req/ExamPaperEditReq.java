
package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷修改参数
 */

@Data
@ApiModel(value = "试卷修改参数")
public class ExamPaperEditReq extends ExamPaperAddReq {

    @ApiModelProperty(value = "试卷编码", required = true)
    @NotBlank(message = "试卷编码不能为空")
    private String paperId;

}
