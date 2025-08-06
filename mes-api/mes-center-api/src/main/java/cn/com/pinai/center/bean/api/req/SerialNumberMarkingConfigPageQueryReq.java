package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "喷码配置表分页查询入参")
public class SerialNumberMarkingConfigPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "物料编码")
    private String materialCode;

    @ApiModelProperty(value = "明码")
    private String plainCode;

    @ApiModelProperty(value = "类别：1--一行明码(固定英文+年月日)；2--两行明码(固定英文;年月日)；3--两行明码(YB+年;月日)")
    private Integer category;

    @ApiModelProperty(value = "创建用户")
    private String createNickname;

    @ApiModelProperty(value = "创建时期区间")
    private List<Date> createTimeInterval;
}