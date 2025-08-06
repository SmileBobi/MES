package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "CCD图片返回参数")
public class CcdPictureOutInfo {

    @ApiModelProperty(value = "图片数量")
    private Integer total;

    @ApiModelProperty(value = "图片列表")
    private List<String> list;


}
