package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入喷码重绘数据
 *
 * @author sw
 * @date 2022/9/14
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportCodeRepaint extends ImportRequest {

    @ExcelProperty(value = "原序列号")
    private String oldProductionCode;

    @ExcelProperty(value = "新序列号")
    private String newProductionCode;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(oldProductionCode, "设备编号不能为空");
        ParamHelper.notBlank(newProductionCode, "序列号不能为空");
    }
}
