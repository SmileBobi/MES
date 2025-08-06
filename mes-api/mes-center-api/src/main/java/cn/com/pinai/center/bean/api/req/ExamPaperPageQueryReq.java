
package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷信息分页查询
 */

@Data
@ApiModel(value = "试卷信息分页查询")
public class ExamPaperPageQueryReq extends PageQueryRequest {

    @ApiModelProperty("试卷编码")
    private String paperId;

    @ApiModelProperty("试卷名称")
    private String paperName;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "修改人")
    private String updateUserName;

    @ApiModelProperty(value = "修改时间间隔")
    private List<Date> updateTimeInterval;

}
