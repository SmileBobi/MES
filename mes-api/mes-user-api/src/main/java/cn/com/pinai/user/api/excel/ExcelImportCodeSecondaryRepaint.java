package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入喷码二次重绘数据
 *
 * @author sw
 * @date 2024/10/31
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportCodeSecondaryRepaint extends ImportRequest {

    @ExcelProperty(value = "产品序列号")
    private String materialProductionCode;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(materialProductionCode, "产品序列号不能为空");
    }
}
