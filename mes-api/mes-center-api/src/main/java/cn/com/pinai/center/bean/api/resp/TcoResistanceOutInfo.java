package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @description TCO电测阻值规则输出信息
 * @date 2024/11/04
 * @author ljz
 */
@Data
@ApiModel(value = "TCO电测阻值规则输出信息")
public class TcoResistanceOutInfo {
    @ApiModelProperty("ID")
    private Long id;

    @ApiModelProperty("机种id")
    private String machineTypeId;

    @ApiModelProperty("机种名称")
    private String machineTypeName;

    @ApiModelProperty("电阻上限")
    private Double resistanceUpperLimit;

    @ApiModelProperty("电阻下限")
    private Double resistanceLowerLimit;

    @ApiModelProperty("单据状态:已审核、未审核")
    private Integer status;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;
}
