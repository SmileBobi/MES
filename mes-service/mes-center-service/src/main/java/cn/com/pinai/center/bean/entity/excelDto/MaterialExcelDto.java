package cn.com.pinai.center.bean.entity.excelDto;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author sw
 * @date 2021/12/20 15:48
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MaterialExcelDto implements Serializable {
    /**
     * 物料编码
     */
    @ColumnWidth(18)
    @ExcelProperty(value = "物料编码", index = 0)
    private String code;

    /**
     * 物料名称
     */
    @ColumnWidth(18)
    @ExcelProperty(value = "物料名称", index = 1)
    private String name;

    /**
     * 规格
     */
    @ColumnWidth(18)
    @ExcelProperty(value = "规格", index = 2)
    private String norms;

    /**
     * 原料标记
     */
    @ColumnWidth(18)
    @ExcelProperty(value = "原料标记", index = 3)
    private String sign;

    /**
     * 物料类型
     */
    @ColumnWidth(18)
    @ExcelProperty(value = "物料类型", index = 4)
    private String type;

    /**
     * 物料组
     */
    @ColumnWidth(18)
    @ExcelProperty(value = "物料组", index = 5)
    private String group;

    /**
     * 物料来源
     */
    @ColumnWidth(18)
    @ExcelProperty(value = "物料来源", index = 6)
    private String source;

    /**
     * 基本单位
     */
    @ColumnWidth(18)
    @ExcelProperty(value = "基本单位", index = 7)
    private String company;

    /**
     * 默认仓库
     */
    @ColumnWidth(18)
    @ExcelProperty(value = "默认仓库", index = 8)
    private String warehouse;

    /**
     * ABC分类
     */
    @ColumnWidth(18)
    @ExcelProperty(value = "ABC分类", index = 13)
    private String classify;

    /**
     * 是否专案
     */
    @ColumnWidth(18)
    @ExcelProperty(value = "是否专案", index = 14)
    private String isProject;
}
