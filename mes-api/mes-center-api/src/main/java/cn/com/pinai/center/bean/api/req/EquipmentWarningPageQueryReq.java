package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "分页查询入参")
public class EquipmentWarningPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "设备编号")
    private String equipmentId;


    @ApiModelProperty(value = "设备名称")
    private String equipmentName;


    @ApiModelProperty(value = "异常类型")
    private Integer warningType;


    @ApiModelProperty(value = "记录创建时间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "异常时间")
    private List<Date> warningTimeInterval;

    @ApiModelProperty(value = "操作员")
    private String createUserName;

}