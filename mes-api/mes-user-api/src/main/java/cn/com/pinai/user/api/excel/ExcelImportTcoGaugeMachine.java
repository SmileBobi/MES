package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入TCO治具与机种关联表数据
 *
 * @author ljz
 * @date 2024/11/18
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportTcoGaugeMachine extends ImportRequest {

    @ExcelProperty(value = "治具编码")
    private String gaugeCode;

    @ExcelProperty(value = "机种名称")
    private String machineTypeName;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(gaugeCode, "治具编码不能为空");
        ParamHelper.notBlank(machineTypeName, "机种名称不能为空");
    }
}
