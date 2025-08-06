package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class BadOutput {
    @ApiModelProperty(value = "原因")
    private String name;
    @ApiModelProperty(value = "次数")
    private String value;
}
