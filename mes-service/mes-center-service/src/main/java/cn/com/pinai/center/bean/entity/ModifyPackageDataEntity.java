package cn.com.pinai.center.bean.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 手动修改数据
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ModifyPackageDataEntity {
    //序列号
    @ExcelProperty("箱号")
    private String packageCode;
}
