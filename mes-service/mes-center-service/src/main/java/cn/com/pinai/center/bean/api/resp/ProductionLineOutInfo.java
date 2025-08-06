package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class ProductionLineOutInfo extends CommonOutput {

    @ApiModelProperty("产线编号")
    private String productionLineId;

    @ApiModelProperty("产线名称")
    private String name;

    @ApiModelProperty("审核状态")
    private Integer status;

    @ApiModelProperty("所属机种编号")
    private String machineTypeId;

    @ApiModelProperty("机种名称")
    private String machineTypeName;

    @ApiModelProperty("备注")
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
