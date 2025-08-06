package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "扫码报工数量查询入参")
public class ScanCodeReportPackageCodeReq extends PageQueryRequest {

    @ApiModelProperty(value = "箱号")
    private String packageCode;

}