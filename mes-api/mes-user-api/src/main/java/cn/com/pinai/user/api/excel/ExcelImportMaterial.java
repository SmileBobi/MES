package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入物料
 *
 * @author sw
 * @date 2021/12/30
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportMaterial extends ImportRequest {

    @ExcelProperty(value = "物料编码")
    private String code;

    @ExcelProperty(value = "物料名称")
    private String name;

    @ExcelProperty("规格")
    private String norms;

    @ExcelProperty("原料标记")
    private String sign;

    @ExcelProperty("物料类型")
    private String type;

    @ExcelProperty("物料组")
    private String materialGroup;

    @ExcelProperty(value = "物料来源")
    private String source;

    @ExcelProperty(value = "基本单位")
    private String company;

    @ExcelProperty(value = "默认仓库")
    private String warehouse;

    @ExcelProperty(value = "ABC分类")
    private String classify;

    @ExcelProperty(value = "是否专案")
    private String isProject;

    @ExcelProperty(value = "原料Cu数")
    private Integer cuNum;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(code, "物料编码不能为空");
        ParamHelper.notBlank(name, "物料名称不能为空");
        ParamHelper.notBlank(materialGroup, "物料组不能为空");
        ParamHelper.notBlank(source, "物料来源不能为空");
        ParamHelper.notBlank(company, "基本单位不能为空");
        ParamHelper.notBlank(warehouse, "默认仓库不能为空");
        ParamHelper.notBlank(classify, "ABC分类不能为空");
        ParamHelper.notBlank(isProject, "是否专案不能为空");
    }
}
