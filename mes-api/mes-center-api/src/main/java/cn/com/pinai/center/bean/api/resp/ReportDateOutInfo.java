package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
@ApiModel(value = "报工时间返参")
public class ReportDateOutInfo extends CommonOutput {

    @ApiModelProperty(value = "产品序列号")
    @ExcelProperty(value = "产品序列号", index = 0)
    @ColumnWidth(20)
    private String materialProductionCode;

    @ColumnWidth(18)
    @ApiModelProperty(value = "焊接报工")
    @ExcelProperty(value = "焊接时间", index = 1)
    private String operationTime1001;

    @ColumnWidth(18)
    @ApiModelProperty(value = "激光焊接")
    @ExcelProperty(value = "激光焊接", index = 2)
    private String operationTime1005;

    @ColumnWidth(18)
    @ApiModelProperty(value = "CCD报工")
    @ExcelProperty(value = "CCD报工", index = 3)
    private String operationTime1002;

    @ColumnWidth(18)
    @ApiModelProperty(value = "压合报工")
    @ExcelProperty(value = "压合报工", index = 4)
    private String operationTime1008;

    @ColumnWidth(18)
    @ApiModelProperty(value = "电阻报工")
    @ExcelProperty(value = "电阻报工", index = 5)
    private String operationTime1003;

    @ColumnWidth(18)
    @ApiModelProperty(value = "焊盘检验")
    @ExcelProperty(value = "焊盘检验", index = 6)
    private String operationTime1012;

    @ColumnWidth(18)
    @ApiModelProperty(value = "总检报工")
    @ExcelProperty(value = "总检报工", index = 7)
    private String operationTime1006;

    @ColumnWidth(18)
    @ApiModelProperty(value = "外观检报工")
    @ExcelProperty(value = "外观检报工", index = 8)
    private String operationTime1007;

    @ColumnWidth(18)
    @ApiModelProperty(value = "NTC报工")
    @ExcelProperty(value = "NTC报工", index = 9)
    private String operationTime1010;

    @ColumnWidth(18)
    @ApiModelProperty(value = "开裂检测")
    @ExcelProperty(value = "开裂检测", index = 10)
    private String operationTime1009;

    @ColumnWidth(18)
    @ApiModelProperty(value = "开胶检测")
    @ExcelProperty(value = "开胶检测", index = 11)
    private String operationTime1011;

    @ColumnWidth(18)
    @ApiModelProperty(value = "包装报工")
    @ExcelProperty(value = "包装报工", index = 12)
    private String operationTime1004;
}
