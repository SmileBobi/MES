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
 * 工序查询请求
 *
 * @author sw
 * @date 2021/12/24
 */
@Data
@ApiModel(value = "工序查询入参")
public class WorkProcedureQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "单据编号")
    private String code;

    @ApiModelProperty(value = "预警工序")
    private Integer warningProcedure;

    @ApiModelProperty(value = "工序名称")
    private String name;

    @ApiModelProperty(value = "单据状态：1. 已审核   2. 未审核")
    private Integer status;

    @ApiModelProperty(value = "创建人")
    private Integer createUser;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}
