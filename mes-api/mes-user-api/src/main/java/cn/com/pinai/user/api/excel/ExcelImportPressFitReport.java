package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入压合报工
 *
 * @author sw
 * @date 2023/8/01
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportPressFitReport extends ImportRequest {

    @ExcelProperty(value = "设备编号")
    private String equipmentId;

    @ExcelProperty(value = "序列号")
    private String materialProductionCode;

    @ExcelIgnore
    private Integer result = 1;

    @ExcelIgnore
    private String reportType = "1008";

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(equipmentId, "设备编号不能为空");
        ParamHelper.notBlank(materialProductionCode, "序列号不能为空");
    }
}
