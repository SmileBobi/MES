package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "检验规格返回参数")
public class InspectNormsOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "检验项编码")
    private String inspectCode;

    @ApiModelProperty(value = "检验项名称")
    private String inspectName;

    @ApiModelProperty(value = "方法/仪器")
    private String method;

    @ApiModelProperty(value = "检验规格")
    private String norms;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

    @ApiModelProperty(value = "料号")
    private String materialCode;

}