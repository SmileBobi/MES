package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class ExamQuestionAnswerReq {

    @ApiModelProperty("员工ID")
    private String userId;

    @ApiModelProperty("试卷编码")
    private String paperId;

    @ApiModelProperty("试题ID")
    private String questionId;

    @ApiModelProperty("是否是选择题(1是0否)")
    private String isSelect;

    @ApiModelProperty("试题答案(非选择题)")
    private String questionResult;

    @ApiModelProperty("试题答案(选择题)")
    private List<String> questionResults;

}
