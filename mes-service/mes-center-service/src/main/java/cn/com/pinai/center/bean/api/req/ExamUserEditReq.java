
package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;

@Data
@ApiModel(value = "用户试卷修改参数")
public class ExamUserEditReq extends CommonRequest {

    @ApiModelProperty(value = "用户试卷ID", required = true)
    @NotBlank(message = "用户试卷ID不能为空")
    private String userExamId;

    @ApiModelProperty(value = "用户ID", required = true)
    @NotBlank(message = "用户ID不能为空")
    private String userId;

    @ApiModelProperty(value = "试卷编码")
    private String paperId;

    @ApiModelProperty(value = "考试状态", required = true)
    @NotBlank(message = "考试状态不能为空")
    private String examStatus;

    @ApiModelProperty(value = "考试开始时间")
    private Date startTime;

    @ApiModelProperty(value = "考试结束时间")
    private Date endTime;
}
