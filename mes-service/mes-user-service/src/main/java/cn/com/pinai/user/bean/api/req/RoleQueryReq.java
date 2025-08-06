package cn.com.pinai.user.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 角色查询入参
 *
 * @author pinai
 * @date 2021/12/16
 */
@Data
@ApiModel(value = "角色查询入参")
public class RoleQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "角色编号")
    private String roleId;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "状态")
    private Boolean enableState;

    @ApiModelProperty(value = "创建日期区间")
    private List<Date> createTimeInterval;
}
