package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "分页查询入参")
public class GaugeSpotCheckItemsPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "点检类别(1,日点检；2，月点检)")
    private Integer spotCheckType;

    @ApiModelProperty(value = "点检项内容")
    private String content;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

    @ApiModelProperty(value = "创建时间区间")
    private List<Date> createTimeInterval;

}