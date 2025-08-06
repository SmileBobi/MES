package cn.com.pinai.user.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 权限树出信息
 *
 * @author pinai
 * @date 2021/12/27
 */
@Data
@ApiModel(value = "权限树输出信息")
public class PermissionTreeOutInfo extends CommonOutput {

    @ApiModelProperty(value = "权限编号")
    private String permissionId;

    @ApiModelProperty(value = "父级编号")
    private String parentId;

    @ApiModelProperty(value = "权限名称")
    private String name;

    @ApiModelProperty(value = "权限路径")
    private String path;

    @ApiModelProperty(value = "权限类型")
    private String type;

    @ApiModelProperty(value = "权限标识")
    private String identification;

    @ApiModelProperty(value = "子权限")
    private List<PermissionTreeOutInfo> children;

}
