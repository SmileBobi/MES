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
public class PackageCodeDataEntity {
    //箱号
    @ExcelProperty("箱号")
    private String packageCode;
}
