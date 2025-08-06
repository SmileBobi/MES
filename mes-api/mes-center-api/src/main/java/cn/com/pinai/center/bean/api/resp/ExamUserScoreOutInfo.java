
package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "员工成绩信息")
public class ExamUserScoreOutInfo {

    @ApiModelProperty("id")
    private Long id;

    @ApiModelProperty("员工ID")
    private String userId;

    @ApiModelProperty("员工姓名")
    private String userName;

    @ApiModelProperty("手机号")
    private String phone;

    @ApiModelProperty("试卷编码")
    private String paperId;

    @ApiModelProperty("试卷名称")
    private String paperName;

    @ApiModelProperty("得分")
    private Double score;

    @ApiModelProperty(value = "考试完成时间")
    private Date examTime;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;
}
