package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;

@Data
@ApiModel(value = "厂内标签信息")
public class FactoryLabelAddReq extends CommonRequest {

    @ApiModelProperty(value = "客户ID", required = true)
    @NotBlank(message = "客户不能为空")
    private String customId;

    @ApiModelProperty(value = "厂内料号", required = true)
    @NotBlank(message = "厂内料号不能为空")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号", required = true)
    @NotBlank(message = "客户料号不能为空")
    private String customMaterialNumber;

    @ApiModelProperty(value = "数量", required = true)
    @NotBlank(message = "数量不能为空")
    private Integer quantity;

    @ApiModelProperty(value = "生产日期", required = true)
    @NotBlank(message = "生产日期不能为空")
    @JsonFormat(locale = "zh", pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date productionDate;

    private Integer printNum;

    @ApiModelProperty(value = "线别", required = true)
    @NotBlank(message = "线别不能为空")
    private String productionLine;

    @ApiModelProperty(value = "设备编码")
    private String equipmentId;

    @ApiModelProperty(value = "DC")
    private String dc;


}
