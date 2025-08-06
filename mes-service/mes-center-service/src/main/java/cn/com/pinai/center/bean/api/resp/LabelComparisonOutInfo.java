package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "标签对比信息")
public class LabelComparisonOutInfo extends CommonOutput {

    @ApiModelProperty(value = "客户编码")
    private String customCode;

    @ApiModelProperty(value = "客户标签")
    private String customLabel;

    @ApiModelProperty(value = "厂内标签")
    private String factoryLabel;

    @ApiModelProperty(value = "客户标签数量")
    private Double customLabelCount;

    @ApiModelProperty(value = "结果【1-OK;0-NG】")
    private Integer result;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;


}
