package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author ljz
 * @description TCO电测阻值规则新增参数
 * @date 2024/11/18
 */
@Data
@ApiModel(value = "TCO治具与机种关联新增参数")
public class TcoGaugeMachineAddReq extends CommonRequest {

    @ApiModelProperty(value = "治具编码", required = true)
    private String gaugeCode;

    @ApiModelProperty(value = "机种名称", required = true)
    private String machineTypeName;

}
