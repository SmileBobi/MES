package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 批量导入箱号查询报工数据
 *
 * @author ljz
 * @date 2025/1/3
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportPackageCode extends ImportRequest {

    @ExcelProperty(value = "箱号")
    @ColumnWidth(20)
    private String packageCode;


    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(packageCode, "箱号不能为空");
    }
}
