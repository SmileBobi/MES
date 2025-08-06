package cn.com.pinai.user.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 权限查询
 *
 * @author pinai
 * @date 2021/12/16
 */
@Data
@ApiModel(value = "权限查询")
public class PermissionQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "权限编号")
    private String permissionId;

    @ApiModelProperty(value = "权限名称")
    private String name;

    @ApiModelProperty(value = "权限类型")
    private String type;

    @ApiModelProperty(value = "状态")
    private Boolean status;

    @ApiModelProperty(value = "创建日期区间")
    private List<Date> createTimeInterval;
}
