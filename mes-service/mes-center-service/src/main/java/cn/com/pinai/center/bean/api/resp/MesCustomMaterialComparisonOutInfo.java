package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "客户物料对照信息")
public class MesCustomMaterialComparisonOutInfo extends CommonOutput {

    @ApiModelProperty(value = "编号")
    private String serialNumber;

    @ApiModelProperty(value = "客户号")
    private String customId;

    @ApiModelProperty(value = "场内料号")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号")
    private String customMaterialNumber;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "最新一次打印的包装箱号编码")
    private String printNumber;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

}
