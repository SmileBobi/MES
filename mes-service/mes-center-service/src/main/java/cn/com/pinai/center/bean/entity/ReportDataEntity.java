package cn.com.pinai.center.bean.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 批量查询
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReportDataEntity {
    //序列号
    @ExcelProperty("产品序列号")
    private String materialProductionCode;
}
