
package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "用户试卷信息")
public class ExamUserOutInfo {

    @ApiModelProperty("id")
    private Long id;

    @ApiModelProperty("用户ID")
    private String userId;

    @ApiModelProperty("试卷编码")
    private String paperId;

    /**
     * 试卷名称
     */
    @ApiModelProperty("试卷编码")
    private String paperName;

    @ApiModelProperty("试题数量")
    private Integer questionCount;

    @ApiModelProperty("题时长（分钟）")
    private Integer examDuration;

    @ApiModelProperty("试卷状态(1-已创建，2-已发卷，3-已收卷)")
    private String paperStatus;

    @ApiModelProperty("考试状态(1-未开始，2-进行中，3-已交卷)")
    private String examStatus;

    @ApiModelProperty(value = "考试开始时间")
    private Date startTime;

    @ApiModelProperty(value = "考试结束时间")
    private Date endTime;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;
}
