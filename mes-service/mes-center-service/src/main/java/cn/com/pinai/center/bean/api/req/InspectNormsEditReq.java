package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "检验规格编辑入参")
public class InspectNormsEditReq extends CommonRequest {


    @ApiModelProperty(value = "")
    private Integer id;


    @ApiModelProperty(value = "检验项编码")
    private String inspectCode;


    @ApiModelProperty(value = "检验项名称")
    private String inspectName;


    @ApiModelProperty(value = "方法/仪器")
    private String method;


    @ApiModelProperty(value = "检验规格")
    private String norms;

    @ApiModelProperty(value = "所属料号")
    private String materialCode;


}