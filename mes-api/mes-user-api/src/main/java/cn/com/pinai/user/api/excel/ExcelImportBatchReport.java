package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 批量导入产品序列号查询报工数据
 *
 * @author sw
 * @date 2022/9/14
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportBatchReport extends ImportRequest {

    @ExcelProperty(value = "产品序列号")
    @ColumnWidth(20)
    private String materialProductionCode;


    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(materialProductionCode, "产品序列号不能为空");
    }
}
