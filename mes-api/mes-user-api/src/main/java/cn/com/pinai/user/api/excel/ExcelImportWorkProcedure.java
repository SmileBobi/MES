package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入工序
 *
 * @author sw
 * @date 2021/12/30
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportWorkProcedure extends ImportRequest {

    @ExcelProperty(value = "工序编号")
    private String code;

    @ExcelProperty(value = "工序名称")
    private String name;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(code, "工序编号不能为空");
        ParamHelper.notBlank(name, "工序名称不能为空");
    }
}
