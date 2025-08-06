package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "编辑入参")
public class PackageRecordsEditReq extends CommonRequest {


    @ApiModelProperty(value = "")
    private Integer id;


    @ApiModelProperty(value = "箱号")
    private String packageCode;


    @ApiModelProperty(value = "箱子容量")
    private Integer packageCapacity;


    @ApiModelProperty(value = "完成数量")
    private Integer accomplishQuantity;


    @ApiModelProperty(value = "操作人")
    private String operationUser;


    @ApiModelProperty(value = "操作时间")
    private Date operationTime;

    @ApiModelProperty(value = "状态")
    private Integer status;

}