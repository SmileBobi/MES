package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "箱号管理信息分页查询")
public class BoxNumberManagementPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "箱号编码")
    private String boxNumber;

    @ApiModelProperty(value = "状态：1 标准 ，2 尾箱")
    private Integer status;

    @ApiModelProperty(value = "允许天数")
    private Integer daysAllowed;

    @ApiModelProperty(value = "是否锁定")
    private String isLock;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "修改时间间隔")
    private List<Date> updateTimeInterval;

}
