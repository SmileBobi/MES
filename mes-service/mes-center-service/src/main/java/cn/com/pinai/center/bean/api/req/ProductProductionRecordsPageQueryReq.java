package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "产品生产记录表分页查询入参")
public class ProductProductionRecordsPageQueryReq extends PageQueryRequest {


    @ApiModelProperty(value = "")
    private Integer id;


    @ApiModelProperty(value = "物料产品编码")
    private String materialProductCode;


    @ApiModelProperty(value = "物料编码")
    private String materialCode;


    @ApiModelProperty(value = "订单ID")
    private String orderId;


    @ApiModelProperty(value = "机种编号")
    private String machineTypeId;


    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;


    @ApiModelProperty(value = "产品开始时间")
    private Date startTime;


    @ApiModelProperty(value = "产品结束时间")
    private Date endTime;


}