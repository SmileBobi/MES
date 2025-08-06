package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class TestDataPreviewReturnEntity {

    @ApiModelProperty(name = "xPreview" , value = "X管制图数据")
    private  TestDataPreviewEntity xPreview;

    @ApiModelProperty(name = "rPreview" , value = "R管制图数据")
    private  TestDataPreviewEntity rPreview;

}
