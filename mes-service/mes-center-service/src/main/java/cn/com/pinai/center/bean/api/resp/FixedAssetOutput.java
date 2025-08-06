package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;

@Data
@ApiModel(description = "固定资产表返回参数")
public class FixedAssetOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Long id;

    @ApiModelProperty(value = "资产类别")
    private String type;

    @ApiModelProperty(value = "标签号")
    private String tagNum;

    @ApiModelProperty(value = "资产名称")
    private String name;

    @ApiModelProperty(value = "描述")
    private String description;

    @ApiModelProperty(value = "管理部门")
    private String department;

    @ApiModelProperty(value = "启用时间")
    private LocalDate enableDate;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

    @ApiModelProperty(value = "创建人昵称")
    private String createUserName;

    @ApiModelProperty(value = "更新人昵称")
    private String updateUserName;

}