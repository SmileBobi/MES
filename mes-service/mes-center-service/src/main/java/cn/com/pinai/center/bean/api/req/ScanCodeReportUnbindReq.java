package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "扫码报工箱号解绑信息")
public class ScanCodeReportUnbindReq extends CommonRequest {

    @ApiModelProperty(value = "箱号集合")
    private List<String> packageCodeList;
}
