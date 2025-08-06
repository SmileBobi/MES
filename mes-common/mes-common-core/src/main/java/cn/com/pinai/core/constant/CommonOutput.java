package cn.com.pinai.core.constant;

import cn.com.pinai.core.bean.resp.Output;
import com.alibaba.excel.annotation.ExcelIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
public abstract class CommonOutput extends Output {

    @ApiModelProperty(value = "额外信息，设Map值为String以便序列化")
    @ExcelIgnore
    private Map<String, String> extra;

}
