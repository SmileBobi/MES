
package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "员工答题信息")
public class ExamAnswerOutInfo {

    @ApiModelProperty("员工ID")
    private String userId;

    @ApiModelProperty("试卷编码")
    private String paperId;

    @ApiModelProperty("试题ID")
    private String questionId;

    @ApiModelProperty("员工答案")
    private String answerContent;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;
}
