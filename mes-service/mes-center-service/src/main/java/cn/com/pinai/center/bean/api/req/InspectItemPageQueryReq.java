package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "检验项分页查询入参")
public class InspectItemPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "检验项编码")
    private String inspectCode;


    @ApiModelProperty(value = "检验项名称")
    private String inspectName;

    @ApiModelProperty(value = "起始操作时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;
}