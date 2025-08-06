package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
@ApiModel(value = "包装站增加图片信息")
public class MaterialProduceReportAddPictureReq  {

    @ApiModelProperty(value = "物料编码 / 料号")
    @NotEmpty(message = "物料编码不能为空")
    private List<String> materialProductionCodes;

    @ApiModelProperty(value = "图片信息")
    @NotBlank(message = "图片信息不能为空")
    private String extraInfo;


}