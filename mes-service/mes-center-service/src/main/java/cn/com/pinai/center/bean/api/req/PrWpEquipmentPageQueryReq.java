package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "")
public class PrWpEquipmentPageQueryReq extends PageQueryRequest {


    @ApiModelProperty(value = "")
    private Long id;


    @ApiModelProperty(value = "设备code")
    private String equipmentId;


    @ApiModelProperty(value = "设备名称")
    private String equipmentName;


    @ApiModelProperty(value = "工艺路线编号")
    private String processCode;


    @ApiModelProperty(value = "工序编号")
    private String workProcedureCode;


}