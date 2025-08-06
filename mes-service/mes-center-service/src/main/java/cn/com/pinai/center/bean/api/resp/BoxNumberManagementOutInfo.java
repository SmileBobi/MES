package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "箱号管理信息")
public class BoxNumberManagementOutInfo extends CommonOutput {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "箱号编码")
    private String boxNumber;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "允许天数")
    private Integer daysAllowed;

    @ApiModelProperty(value = "已经报工的产品日期")
    private String dateAllowed;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "修改时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "修改人")
    private String updateUser;

    @ApiModelProperty(value = "解绑状态（0：绑定，1：解除绑定）")
    private Integer unbindStatus;

    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;

    @ApiModelProperty(value = "工序名称")
    private String workProcedureName;

    @ApiModelProperty(value = "是否锁定(1:锁定，0：未锁定)")
    private String isLock;

}
