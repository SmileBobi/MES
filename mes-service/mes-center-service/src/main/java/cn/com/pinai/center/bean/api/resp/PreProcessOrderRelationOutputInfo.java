package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "cu标签返回参数")
public class PreProcessOrderRelationOutputInfo extends CommonOutput {


    @ApiModelProperty(value = "")
    private Long id;

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "前制程订单ID")
    private String preProcessOrderId;

    @ApiModelProperty(value = "cu1标签")
    private String cu1;

    @ApiModelProperty(value = "cu2标签")
    private String cu2;

    @ApiModelProperty(value = "cu3标签")
    private String cu3;

    @ApiModelProperty(value = "cu4标签")
    private String cu4;

    @ApiModelProperty(value = "cu5标签")
    private String cu5;

    @ApiModelProperty(value = "cu6标签")
    private String cu6;

    @ApiModelProperty(value = "cu7标签")
    private String cu7;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

}