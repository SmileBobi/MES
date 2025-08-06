
package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷输出信息
 */

@Data
@ApiModel(value = "试卷信息")
public class ExamPaperOutInfo {

    @ApiModelProperty("id")
    private Long id;

    @ApiModelProperty(value = "试卷编码")
    private String paperId;

    @ApiModelProperty(value = "试卷名称")
    private String paperName;

    @ApiModelProperty(value = "试卷配置")
    private String paperConfig;

    @ApiModelProperty(value = "试题数量")
    private Integer questionCount;

    @ApiModelProperty(value = "答题时长（分钟）")
    private Integer examDuration;

    @ApiModelProperty(value = "试卷状态")
    private String status;

    @ApiModelProperty(value = "选择人数")
    private Integer userCount;

    @ApiModelProperty("待分发的员工ID")
    private String pendingUserIds;

    @ApiModelProperty("已分发的员工ID")
    private List<String> pendUserIds;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "修改时间")
    private Date updateTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;

}
