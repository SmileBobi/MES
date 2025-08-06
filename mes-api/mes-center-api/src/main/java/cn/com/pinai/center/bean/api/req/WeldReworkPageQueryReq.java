package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "焊接返工查询入参")
public class WeldReworkPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "产品序列号")
    private String materialProductionCode;

    @ApiModelProperty(value = "物料编码")
    private String materialCode;

    @ApiModelProperty(value = "替换DC")
    private String replaceDc;

    @ApiModelProperty(value = "操作时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

}