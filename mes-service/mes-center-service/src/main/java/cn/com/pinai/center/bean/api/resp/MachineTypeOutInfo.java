package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 机器类型输出信息
 *
 * @author pinai
 * @date 2021/12/22
 */
@Data
public class MachineTypeOutInfo extends CommonOutput {

    @ApiModelProperty("机种名称")
    private Long id;

    @ApiModelProperty("机种名称")
    private String name;

    @ApiModelProperty("机种编号")
    private String machineTypeId;

    @ApiModelProperty("机种状态")
    private Integer status;

    @ApiModelProperty("机种状态名称")
    private String statusDesc;

    @ApiModelProperty("车间编号")
    private String workshopId;

    @ApiModelProperty(value = "车间名称")
    private String workshopName;

    @ApiModelProperty("机种备注")
    private String remark;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户")
    private String createUser;

    @ApiModelProperty("创建用户名称")
    private String createUserName;

    @ApiModelProperty("修改用户名称")
    private String updateUserName;
}
