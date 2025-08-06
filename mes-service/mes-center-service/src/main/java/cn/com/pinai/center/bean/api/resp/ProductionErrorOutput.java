package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@ApiModel(description = "生产异常原因表返回参数")
public class ProductionErrorOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "单据编码")
    private String errorCode;

    @ApiModelProperty(value = "异常原因")
    private String errorReason;

    @ApiModelProperty(value = "单据状态：1. 已审核   2. 未审核")
    private Integer status;

    @ApiModelProperty(value = "审核用户")
    private String checkUser;

    @ApiModelProperty(value = "审核时间")
    private LocalDateTime checkTime;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

}