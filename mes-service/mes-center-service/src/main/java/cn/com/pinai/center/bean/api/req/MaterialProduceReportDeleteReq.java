package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "物料工序报工表")
public class MaterialProduceReportDeleteReq {


    @ApiModelProperty(value = "报工类型")
    private List<String> reportTypes;

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    private String materialProductionCode;

}