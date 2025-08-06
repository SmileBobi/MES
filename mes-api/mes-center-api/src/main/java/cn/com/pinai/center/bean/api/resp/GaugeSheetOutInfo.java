package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 治具图纸
 */
@Data
public class GaugeSheetOutInfo extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "图纸编码")
    private String sheetCode;

    @ApiModelProperty(value = "图纸名称")
    private String sheetName;

    @ApiModelProperty(value = "上传地址")
    private String sheetFileAddress;

    @ApiModelProperty(value = "上传时间")
    private Date createTime;

    @ApiModelProperty(value = "上传人名称")
    private String createUserName;

}
