package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "物料产品批次表返回参数")
public class MaterialBatchCacheOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "物料编码")
    private String code;

    @ApiModelProperty(value = "物料名称")
    private String name;

    @ApiModelProperty(value = "批次数")
    private Integer batchNum;

    @ApiModelProperty(value = "批次1名称")
    private String batch1Name;

    @ApiModelProperty(value = "批次2名称")
    private String batch2Name;

    @ApiModelProperty(value = "批次3名称")
    private String batch3Name;

    @ApiModelProperty(value = "批次4名称")
    private String batch4Name;

    @ApiModelProperty(value = "批次1值")
    private String batch1Value;

    @ApiModelProperty(value = "批次2值")
    private String batch2Value;

    @ApiModelProperty(value = "批次3值")
    private String batch3Value;

    @ApiModelProperty(value = "批次4值")
    private String batch4Value;

    @ApiModelProperty(value = "旧批次1值")
    private String oldBatch1Value;

    @ApiModelProperty(value = "旧批次2值")
    private String oldBatch2Value;

    @ApiModelProperty(value = "旧批次3值")
    private String oldBatch3Value;

    @ApiModelProperty(value = "旧批次4值")
    private String oldBatch4Value;

    @ApiModelProperty(value = "扣除方式(投料：release，投料标签：releaseLabel）")
    private String deductType;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

    @ApiModelProperty(value = "拼接使用")
    private String montage1Use;

    @ApiModelProperty(value = "拼接使用")
    private String montage2Use;

    @ApiModelProperty(value = "拼接使用")
    private String montage3Use;

    @ApiModelProperty(value = "拼接使用")
    private String montage4Use;

}