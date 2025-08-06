
package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 试卷题目输出信息
 */

@Data
@ApiModel(value = "试卷题目输出信息")
public class ExamPaperQuestionOutInfo {

    @ApiModelProperty(value = "主键ID")
    private Long id;

    @ApiModelProperty(value = "试卷编码")
    private String paperId;

    @ApiModelProperty(value = "试题唯一标识")
    private String questionId;

    @ApiModelProperty(value = "题目顺序")
    private Integer questionOrder;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "修改时间")
    private Date updateTime;
}
