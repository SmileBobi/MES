package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@ApiModel(description = "物料清单表返回参数")
public class MaterialBillOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "物料编码")
    private String materialCode;

    @ApiModelProperty(value = "物料名称")
    private String materialName;

    @ApiModelProperty(value = "TCO物料编码")
    private String tcoMaterialCode;

    @ApiModelProperty(value = "TCO物料名称")
    private String tcoMaterialName;

    @ApiModelProperty(value = "单位")
    private String company;

    @ApiModelProperty(value = "用量")
    private BigDecimal dosage;

    @ApiModelProperty(value = "单据状态：1. 已审核   2. 未审核")
    private Integer billState;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

}