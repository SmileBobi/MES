package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "证书上传文件表删除入参")
public class CertificateUploadFileDelReq extends CommonRequest {


    @ApiModelProperty(value = "需要删除的id")
    private Integer id;

}