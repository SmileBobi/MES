package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "制程条件管制分页查询入参")
public class ProcessConditionControlPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "工序名称（管制内容）")
    private String workProcedureName;

    @ApiModelProperty(value = "起始操作时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

}