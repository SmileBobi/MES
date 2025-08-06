package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("开裂批量操作请求")
public class CrackOperationReq extends CommonRequest {

    @ApiModelProperty(value = "序列号列表")
    private List<String> materialProductionCodes;
}
