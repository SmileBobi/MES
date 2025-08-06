package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "客户物料对照分页查询")
public class MesCustomMaterialComparisonPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "编号")
    private String serialNumber;

    @ApiModelProperty(value = "客户号")
    private String customId;

    @ApiModelProperty(value = "厂内料号")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号")
    private String customMaterialNumber;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;

}
