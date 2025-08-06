package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "工程试做文件信息")
public class GaugeEngineerOutput extends CommonOutput {
    @ApiModelProperty(value = "治具编码")
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    private String gaugeName;

    @ApiModelProperty(value = "文件名称")
    private String engineerFileName;

    @ApiModelProperty(value = "文件地址（桶/文件名称）")
    private String engineerFileAddress;

    @ApiModelProperty(value = "原文件名称")
    private String originalFileName;

    @ApiModelProperty(value = "操作人")
    private String createUser;

    @ApiModelProperty(value = "操作人名称")
    @ExcelIgnore
    private String createUserName;

    @ApiModelProperty(value = "操作时间")
    private Date createTime;

}
