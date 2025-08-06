package cn.com.pinai.user.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 用户查询请求
 *
 * @author pinai
 * @date 2021/12/16
 */
@Data
@ApiModel(value = "任务查询入参")
public class UserQueryPageReq extends PageQueryRequest {

    @ApiModelProperty(value = "用户工号")
    private String userId;

    @ApiModelProperty(value = "用户名称")
    private String nickname;

    @ApiModelProperty(value = "用户手机号")
    private String phone;

    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "创建日期区间")
    private List<Date> createTimeInterval;
}
