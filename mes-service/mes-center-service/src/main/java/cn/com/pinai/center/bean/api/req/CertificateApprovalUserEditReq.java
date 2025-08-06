package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "证书审批人表编辑入参")
public class CertificateApprovalUserEditReq extends CommonRequest {


    @ApiModelProperty(value = "")
    private Integer id;


    @ApiModelProperty(value = "手机号")
    private String phone;


    @ApiModelProperty(value = "1:工程部 2：品保部")
    private Integer department;


}