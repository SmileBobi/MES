package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportTest extends ImportRequest {

    @ExcelProperty(value = "ID")
    private String id;

    @ExcelProperty(value = "标题")
    private String title;

    @ExcelProperty(value = "数字")
    private Integer intValue;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(id, "ID不能为空");
        ParamHelper.nonNull(intValue, "数字不能为空");
    }
}
