package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.req.PageQueryRequest;
import cn.com.pinai.core.enums.QueryType;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 预警邮箱查询请求
 *
 * @author junhe
 * @date 2024/05/27
 */
@Data
@ApiModel(value = "预警邮箱查询入参")
public class WorkProcedureWarningEmailQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "被通知人姓名")
    private String emailUser;

    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "创建人")
    private Integer createUser;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "通知类型 1-预警 2-工时")
    private String type;

}
