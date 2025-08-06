package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "焊盘校验子表(序列号点位表)")
public class SolderPadMaterialPointPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    private String materialProductionCode;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    private Integer result;

    @ApiModelProperty(value = "点位")
    private String point;

    @ApiModelProperty(value = "额外信息(点位信息、结果、图片路径)")
    private String extraInfo;

    @ApiModelProperty(value = "报工时间区间")
    private List<Date> operationTimeInterval;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

}