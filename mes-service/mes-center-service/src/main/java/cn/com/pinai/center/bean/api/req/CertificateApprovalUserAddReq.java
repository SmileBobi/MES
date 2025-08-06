package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "证书审批人表新增入参")
public class CertificateApprovalUserAddReq extends CommonRequest {

    @ApiModelProperty(value = "用户编号")
    private String userId;


    @ApiModelProperty(value = "姓名")
    private String nickname;


    @ApiModelProperty(value = "手机号")
    private String phone;


    @ApiModelProperty(value = "1:工程部 2：品保部")
    private Integer department;


}