package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "生产异常原因表分页查询入参")
public class ProductionErrorPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "单据编码")
    private String errorCode;


    @ApiModelProperty(value = "异常原因")
    private String errorReason;


    @ApiModelProperty(value = "单据状态：1. 已审核   2. 未审核")
    private Integer status;


    @ApiModelProperty(value = "创建人")
    private String createNickname;


    @ApiModelProperty(value = "创建日期区间")
    private List<Date> createTimeInterval;
}