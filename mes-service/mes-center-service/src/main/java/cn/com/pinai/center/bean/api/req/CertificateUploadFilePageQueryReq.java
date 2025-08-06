package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "证书上传文件表分页查询入参")
public class CertificateUploadFilePageQueryReq extends PageQueryRequest {


    @ApiModelProperty(value = "")
    private Integer id;


    @ApiModelProperty(value = "证书id")
    private Integer certificateId;


    @ApiModelProperty(value = "文件名称")
    private String fileName;


    @ApiModelProperty(value = "原文件名称")
    private String originalFileName;


    @ApiModelProperty(value = "文件链接")
    private String fileAddress;


    @ApiModelProperty(value = "文件状态【1-临时文件；2-永久文件】")
    private Integer status;


}