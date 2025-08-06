package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "厂内标签信息分页查询")
public class FactoryLabelPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "标签编码")
    private String packageCode;

    @ApiModelProperty(value = "客户编码")
    private String customId;

    @ApiModelProperty(value = "厂内料号")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号")
    private String customMaterialNumber;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "线别")
    private String productionLine;

    @ApiModelProperty(value = "设备编码")
    private String equipmentId;

    @ApiModelProperty(value = "DC")
    private String dc;

}
