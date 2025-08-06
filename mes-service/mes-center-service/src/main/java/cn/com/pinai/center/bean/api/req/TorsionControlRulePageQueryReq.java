package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "扭力管控规则信息分页查询")
public class TorsionControlRulePageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "制造站别/工序")
    private String produce;

    @ApiModelProperty(value = "扭力标准")
    private String standard;

    @ApiModelProperty(value = "机器编号")
    private String machineNumber;

    @ApiModelProperty(value = "检验员")
    private String inspector;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;

}
