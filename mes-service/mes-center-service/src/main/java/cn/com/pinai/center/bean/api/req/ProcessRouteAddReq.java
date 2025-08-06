package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@ApiModel(value = "")
public class ProcessRouteAddReq extends CommonRequest {




    @ApiModelProperty(value = "单据编号")
    private String code;


    @ApiModelProperty(value = "工艺名称")
    private String name;


    @ApiModelProperty(value = "工序步骤数")
    private Integer stepNum;


    @ApiModelProperty(value = "工厂编号")
    private String factoryCode;


    @ApiModelProperty(value = "工厂名称")
    private String factoryName;


    @ApiModelProperty(value = "物料编号")
    private String materialCode;


    @ApiModelProperty(value = "物料名称")
    private String materialName;


    @ApiModelProperty(value = "单据状态：1. 已审核   2. 未审核")
    private Integer status;


    @ApiModelProperty(value = "审核用户")
    private String checkUser;


    @ApiModelProperty(value = "审核时间")
    private LocalDateTime checkTime;


}