package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "导出文件实例")
public class ExcelExportTest extends CommonOutput {

    @ApiModelProperty(value = "id")
    @ExcelProperty(value = "ID字段")
    private String id;

    @ApiModelProperty(value = "名称")
    @ExcelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "日期")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ExcelProperty(value = "日期")
    private Date date;

    @ApiModelProperty(value = "整数值")
    @ExcelProperty(value = "整数值")
    @NumberFormat(value = "#")
    private Integer intValue;

    @ExcelIgnore
    @ApiModelProperty(value = "忽略字段")
    private String ignoreField;

}
