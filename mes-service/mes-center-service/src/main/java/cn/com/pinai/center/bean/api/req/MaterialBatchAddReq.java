package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "物料产品批次表新增入参")
public class MaterialBatchAddReq extends CommonRequest {

    @ApiModelProperty(value = "物料编码")
    @NotNull(message = "物料编码不能为空")
    @NotBlank(message = "物料编码不能为空")
    private String code;


    @ApiModelProperty(value = "批次数")
    @NotNull(message = "批次数不能为空")
    private Integer batchNum;


    @ApiModelProperty(value = "批次1名称")
    @NotNull(message = "批次1名称不能为空")
    @NotBlank(message = "批次1名称不能为空")
    private String batch1Name;


    @ApiModelProperty(value = "批次2名称")
    private String batch2Name;


    @ApiModelProperty(value = "批次3名称")
    private String batch3Name;


    @ApiModelProperty(value = "批次3名称")
    private String batch4Name;


    @ApiModelProperty(value = "扣除方式(投料：release，投料标签：releaseLabel）")
    @NotNull(message = "扣除方式不能为空")
    @NotBlank(message = "扣除方式不能为空")
    private String deductType;

    @ApiModelProperty(value = "是否停机清料(1:OK,0:NG)")
    @NotNull(message = "是否停机清料不能为空")
    @NotBlank(message = "是否停机清料不能为空")
    private String isShutdown;

    @ApiModelProperty(value = "点位数")
    @NotNull(message = "点位数")
    private Integer dotNumber;


}