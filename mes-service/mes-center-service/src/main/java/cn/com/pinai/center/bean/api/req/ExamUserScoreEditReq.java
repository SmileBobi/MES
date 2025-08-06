
package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel(value = "员工成绩修改参数")
public class ExamUserScoreEditReq extends CommonRequest {

    @ApiModelProperty(value = "员工ID", required = true)
    @NotBlank(message = "员工ID不能为空")
    private String userId;

    @ApiModelProperty(value = "手机号", required = true)
    @NotBlank(message = "手机号不能为空")
    private String phone;

    @ApiModelProperty(value = "试卷编码")
    private String paperId;

    @ApiModelProperty(value = "试卷名称", required = true)
    @NotBlank(message = "试卷名称不能为空")
    private String paperName;

    @ApiModelProperty(value = "得分", required = true)
    @NotNull(message = "得分不能为空")
    private Double score;

    @ApiModelProperty(value = "考试完成时间", required = true)
    @NotNull(message = "考试完成时间不能为空")
    private Date examTime;

}
