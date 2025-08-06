
package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "用户试卷信息分页查询")
public class ExamUserPageQueryReq extends PageQueryRequest {

    @ApiModelProperty("用户试卷ID")
    private String userExamId;

    @ApiModelProperty("用户ID")
    private String userId;

    @ApiModelProperty("试卷名称")
    private String paperName;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;
}
