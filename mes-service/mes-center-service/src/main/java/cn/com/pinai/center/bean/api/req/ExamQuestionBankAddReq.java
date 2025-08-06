package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "考试题库新增参数")
public class ExamQuestionBankAddReq extends CommonRequest {

    @ApiModelProperty(value = "试题类型(1图片题，2选择题，3判断题)", required = true)
    @NotBlank(message = "试题类型ExamUser")
    private String questionType;

    @ApiModelProperty(value = "机种名称", required = true)
    @NotBlank(message = "机种名称不能为空")
    private String machineTypeName;

    @ApiModelProperty(value = "考察范围", required = true)
    @NotBlank(message = "试题类型不能为空")
    private String scopeId;

    @ApiModelProperty(value = "图片答案")
    private String pictureResult;

    @ApiModelProperty(value = "是否是图片（1:是，0:否）", required = true)
    @NotBlank(message = "是否是图片不能为空")
    private String isPicture;

}
