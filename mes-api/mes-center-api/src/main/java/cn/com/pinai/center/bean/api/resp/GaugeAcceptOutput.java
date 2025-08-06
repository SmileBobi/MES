package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "上传验收文件信息")
public class GaugeAcceptOutput extends CommonOutput {
    @ApiModelProperty(value = "治具编码")
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    private String gaugeName;

    @ApiModelProperty(value = "文件名称")
    private String acceptFileName;

    @ApiModelProperty(value = "文件地址（桶/文件名称）")
    private String acceptFileAddress;

    @ApiModelProperty(value = "原文件名称")
    private String originalFileName;

    @ApiModelProperty(value = "操作人")
    @ExcelIgnore
    private String createUser;

    @ApiModelProperty(value = "操作人名称")
    @ExcelIgnore
    private String createUserName;

    @ApiModelProperty(value = "操作时间")
    private Date createTime;

    @ApiModelProperty(value = "验收时间")
    private Date acceptTime;

}
