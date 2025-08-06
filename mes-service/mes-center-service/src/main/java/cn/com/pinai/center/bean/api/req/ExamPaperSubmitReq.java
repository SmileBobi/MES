package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ExamPaperSubmitReq {

    @ApiModelProperty("员工ID")
    private String userId;

    @ApiModelProperty("试卷编码")
    private String paperId;

    @ApiModelProperty("试题ID")
    private String questionId;

}
