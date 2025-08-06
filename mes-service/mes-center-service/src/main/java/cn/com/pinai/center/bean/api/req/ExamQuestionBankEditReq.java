package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(value = "考试题库修改参数")
public class ExamQuestionBankEditReq extends CommonRequest {

    @ApiModelProperty(value = "主键ID", required = true)
    @NotNull(message = "主键ID不能为空")
    private Long id;

    @ApiModelProperty(value = "试题唯一标识", required = true)
    @NotNull(message = "试题唯一标识不能为空")
    private Integer questionId;

    @ApiModelProperty(value = "试题类型", required = true)
    @NotBlank(message = "试题类型不能为空")
    private String questionType;

    @ApiModelProperty(value = "考察范围编码")
    private String scopeId;

    @ApiModelProperty(value = "试题内容", required = true)
    @NotBlank(message = "试题内容不能为空")
    private String questionContent;

}
