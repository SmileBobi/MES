package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "分页查询入参")
public class GaugePageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "治具编号")
    private String gaugeCode;


    @ApiModelProperty(value = "治具名称")
    private String gaugeName;


    @ApiModelProperty(value = "治具状态：1 正常 2 保养中")
    private Integer gaugeStatus;

    @ApiModelProperty(value = "治具类别：1 报工治具、2 非报工治具")
    private Integer gaugeType;

    @ApiModelProperty(value = "单据状态:已审核、未审核")
    private Integer status;

    @ApiModelProperty(value = "治/模具类别：1 治具、2 模具")
    private String category;

    @ApiModelProperty(value = "报工时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

}