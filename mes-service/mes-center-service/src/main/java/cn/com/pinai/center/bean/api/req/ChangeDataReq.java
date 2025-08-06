package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;

@Data
public class ChangeDataReq {
    @ApiModelProperty(value = "文件流对象")
    private MultipartFile file;

    @ApiModelProperty(value = "开始时间区间")
    private List<Date> startTimeInterval;
}
