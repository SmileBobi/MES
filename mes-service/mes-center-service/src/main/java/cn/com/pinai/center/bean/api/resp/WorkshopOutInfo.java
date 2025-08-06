package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 车间输出信息
 *
 * @author pinai
 * @date 2021/12/22
 */
@Data
public class WorkshopOutInfo extends CommonOutput {

    @ApiModelProperty("车间编号")
    private String workshopId;

    @ApiModelProperty("车间名称")
    private String name;

    @ApiModelProperty("审核状态")
    private Integer status;

    @ApiModelProperty("工厂编号")
    private String factoryId;

    @ApiModelProperty("工厂名称")
    private String factoryName;


    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("创建用户名称")
    private String createUserName;

    @ApiModelProperty("修改用户名称")
    private String updateUserName;
}
