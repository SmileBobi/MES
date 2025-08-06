
package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "员工答题分页查询")
public class ExamAnswerPageQueryReq extends PageQueryRequest {

    @ApiModelProperty("员工ID")
    private String userId;

    @ApiModelProperty("试卷编码")
    private String paperId;

    @ApiModelProperty("试题ID")
    private Integer questionId;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;
}
