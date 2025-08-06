package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "客户信息")
public class CustomOutInfo extends CommonOutput {

    @ApiModelProperty(value = "客户号")
    private String customId;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    /**
     * 单据编号
     */
    private String code;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;

    @ApiModelProperty("修改用户名称")
    private String updateUser;

}
