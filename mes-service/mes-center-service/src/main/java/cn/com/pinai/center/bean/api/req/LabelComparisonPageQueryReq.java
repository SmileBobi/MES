package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "客户信息分页查询")
public class LabelComparisonPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "客户编码")
    private String customCode;

    @ApiModelProperty(value = "客户标签")
    private String customLabel;

    @ApiModelProperty(value = "厂内标签")
    private String factoryLabel;

    @ApiModelProperty(value = "结果【1-OK;0-NG】")
    private Integer result;

    @ApiModelProperty(value = "起始操作时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

}
