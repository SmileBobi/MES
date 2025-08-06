package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @description TCO电测阻值规则分页查询参数
 * @date 2024/11/04
 * @author ljz
 */
@Data
@ApiModel(value = "TCO电测阻值规则信息分页查询")
public class TcoResistancePageQueryReq extends PageQueryRequest {

    @ApiModelProperty("机种id")
    private String machineTypeId;

    @ApiModelProperty("机种名称")
    private String machineTypeName;

    @ApiModelProperty(value = "单据状态:已审核、未审核")
    private Integer status;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;
}
