package cn.com.pinai.center.bean.entity;

import com.alibaba.excel.annotation.ExcelIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class TorsionTestDataImportEntity extends TorsionTestDataEntity {

    @ApiModelProperty(value = "导入类型", required = true)
    @ExcelIgnore
    private Integer importType;

}
