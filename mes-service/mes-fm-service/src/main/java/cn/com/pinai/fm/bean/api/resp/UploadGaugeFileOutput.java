package cn.com.pinai.fm.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "上传文件信息")
public class UploadGaugeFileOutput extends CommonOutput {

    @ApiModelProperty(value = "文件编码")
    private String sheetCode;

    @ApiModelProperty(value = "文件名称")
    private String sheetName;

    @ApiModelProperty(value = "文件地址（桶/文件名称）")
    private String fileAddress;

}
