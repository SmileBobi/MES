package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@ApiModel(description = "物料表返回参数")
public class CertificateOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "物料编码")
    private String code;

    @ApiModelProperty(value = "物料名称")
    private String name;

    @ApiModelProperty(value = "单据状态：1. 已审核   2. 未审核")
    private Integer billState;

    @ApiModelProperty(value = "工程部审核人")
    private String workProcessUser;

    @ApiModelProperty(value = "工程部审核时间")
    private LocalDateTime workProcessTime;

    @ApiModelProperty(value = "工程部审核单据状态：1. 已审核   2. 未审核")
    private Integer workBillState;

    @ApiModelProperty(value = "品保部审核人")
    private String qaProcessUser;

    @ApiModelProperty(value = "品保部审核时间")
    private LocalDateTime qaProcessTime;

    @ApiModelProperty(value = "品保部审核单据状态：1. 已审核   2. 未审核")
    private Integer qaBillState;

    @ApiModelProperty(value = "文件数")
    private Integer fileNum;

    @ApiModelProperty(value = "审核时间")
    private LocalDateTime processTime;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

    @ApiModelProperty("创建用户名称")
    private String createUserName;

    @ApiModelProperty("修改用户名称")
    private String updateUserName;

    @ApiModelProperty(value = "工程部审核人名称")
    private String workProcessUserName;

    @ApiModelProperty(value = "品保部审核人名称")
    private String qaProcessUserName;
}