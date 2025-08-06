package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入客户
 *
 * @author ljz
 * @date 2022/08/02
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportCustom extends ImportRequest {

    @ExcelProperty(value = "客户编码")
    private String customId;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(customId, "客户编码不能为空");
    }
}
