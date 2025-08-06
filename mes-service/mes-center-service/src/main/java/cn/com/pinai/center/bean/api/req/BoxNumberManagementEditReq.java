package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "箱号管理信息")
public class BoxNumberManagementEditReq extends CommonRequest {

    @ApiModelProperty(value = "箱号编码")
    private String boxNumber;

    @ApiModelProperty(value = "状态：1 标准 ，2 尾箱")
    private Integer status;

    @ApiModelProperty(value = "允许天数")
    private Integer daysAllowed;

    @ApiModelProperty(value = "已经报工的产品日期")
    private String dateAllowed;

}
