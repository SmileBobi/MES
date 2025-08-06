package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.UploadFileEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "证书上传文件表新增入参")
public class CertificateUploadFileReq extends CommonRequest {

    @ApiModelProperty(value = "物料编码")
    private String materialCode;

    @ApiModelProperty(value = "物料名称")
    private String materialName;

    @ApiModelProperty(value = "文件地址")
    private List<UploadFileEntity> fileAddress;


}