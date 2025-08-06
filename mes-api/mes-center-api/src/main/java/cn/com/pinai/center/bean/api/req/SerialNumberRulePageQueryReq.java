package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "物料清单表分页查询入参")
public class SerialNumberRulePageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "物料编码")
    private String materialCode;

    @ApiModelProperty(value = "物料名称")
    private String materialName;

    @ApiModelProperty(value = "创建用户")
    private String createNickname;

    @ApiModelProperty(value = "创建时期区间")
    private List<Date> createTimeInterval;
}