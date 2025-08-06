package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <p>
 * 治具履历表信息
 * </p>
 *
 * @author ljz
 */
@Data
public class GaugeResumeEntity {

    @ApiModelProperty(value = "图纸名称")
    private String sheetName;

    @ApiModelProperty(value = "图纸地址")
    private String sheetAddress;

    @ApiModelProperty(value = "量测数据名称")
    private String measurementDataName;

    @ApiModelProperty(value = "量测数据上传地址")
    private String measurementDataAddress;

    @ApiModelProperty(value = "验收文件名称")
    private String acceptName;

    @ApiModelProperty(value = "验收文件地址")
    private String acceptAddress;

    @ApiModelProperty(value = "工程试做文件名称")
    private String engineerName;

    @ApiModelProperty(value = "工程试做文件地址")
    private String engineerAddress;

}