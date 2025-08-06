package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.req.PageQueryRequest;
import cn.com.pinai.core.enums.QueryType;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ManHourCalculationReq extends PageQueryRequest {

    @Query(queryType = QueryType.EQ)
    @ApiModelProperty(name = "version" , value = "版本号")
    private String version;

    @Query(queryType = QueryType.EQ)
    @ApiModelProperty(name = "materialCode" , value = "物料编码")
    private String materialCode;

    @Query(queryType = QueryType.EQ)
    @ApiModelProperty(name = "createUser" , value = "创建用户")
    private String createUser;

    @ApiModelProperty(value = "创建时间间隔")
    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;
}
