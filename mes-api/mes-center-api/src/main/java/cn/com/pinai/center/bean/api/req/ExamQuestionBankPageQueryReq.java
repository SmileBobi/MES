package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "考试题库分页查询")
public class ExamQuestionBankPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "试题唯一标识")
    private Integer questionId;

    @ApiModelProperty(value = "试题类型")
    private String questionType;

    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;

    @ApiModelProperty(value = "考察范围编码")
    private String scopeId;

    @ApiModelProperty(value = "试题内容")
    private String questionContent;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;
}
