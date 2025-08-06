package cn.com.pinai.fm.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "导入导出任务详情")
public class FmImportExportOutInfo extends CommonOutput {

    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "任务ID")
    private String fmTaskId;

    @ApiModelProperty(value = "任务类型【1-导入；2-导出】")
    private Integer taskType;

    @ApiModelProperty(value = "任务标识")
    private String identifier;

    @ApiModelProperty(value = "总量")
    private Integer total;

    @ApiModelProperty(value = "失败数量")
    private Integer failCount;

    @ApiModelProperty(value = "成功数量")
    private Integer successCount;

    @ApiModelProperty(value = "原文件名称")
    private String originalFileName;

    @ApiModelProperty(value = "保存文件名称")
    private String saveFileName;

    @ApiModelProperty(value = "失败文件名称")
    private String failFileName;

    @ApiModelProperty(value = "失败异常描述")
    private String errorMsg;

    @ApiModelProperty(value = "状态")
    private String status;

    @ApiModelProperty(value = "执行时间")
    private Date executionTime;

    @ApiModelProperty(value = "完成时间")
    private Date completeTime;

    @ApiModelProperty(value = "是否成功")
    private Integer isSuccess;

    @ApiModelProperty(value = "导入导出参数")
    private String param;

    @ApiModelProperty(value = "创建时间")
    protected Date createTime;

}
