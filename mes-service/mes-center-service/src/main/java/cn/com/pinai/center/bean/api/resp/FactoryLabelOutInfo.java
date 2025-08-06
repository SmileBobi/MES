package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "厂内标签信息")
public class FactoryLabelOutInfo extends CommonOutput {

    @ApiModelProperty(value = "客户编号")
    private String customId;

    @ApiModelProperty(value = "场内料号")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号")
    private String customMaterialNumber;

    @ApiModelProperty(value = "数量")
    private Integer quantity;

    @ApiModelProperty(value = "箱号编码")
    private String packageCode;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "生产日期")
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
    private Date productionDate;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty(value = "线别")
    private String productionLine;

    @ApiModelProperty(value = "设备编码" )
    private String equipmentId;

    @ApiModelProperty(value = "DC" )
    private String dc;

}
