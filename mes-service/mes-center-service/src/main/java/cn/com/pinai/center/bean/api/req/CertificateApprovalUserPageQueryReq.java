package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "证书审批人表分页查询入参")
public class CertificateApprovalUserPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "姓名")
    private String nickname;


    @ApiModelProperty(value = "手机号")
    private String phone;


    @ApiModelProperty(value = "1:工程部 2：品保部")
    private Integer department;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;

}