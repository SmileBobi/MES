package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @description TCO治具与机种关联分页查询参数
 * @date 2024/11/18
 * @author ljz
 */
@Data
@ApiModel(value = "TCO治具与机种关联信息分页查询")
public class TcoGaugeMachinePageQueryReq extends PageQueryRequest {

    @ApiModelProperty("治具编码")
    private String gaugeCode;

    @ApiModelProperty("机种名称")
    private String machineTypeName;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;
}
