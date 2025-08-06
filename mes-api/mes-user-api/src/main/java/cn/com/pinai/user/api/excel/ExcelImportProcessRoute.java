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
public class ExcelImportProcessRoute extends ImportRequest {

    @ExcelProperty(value = "工艺路线名称")
    private String name;

    @ExcelProperty(value = "物料编码")
    private String materialCode;

    @ExcelProperty("工序数")
    private String stepNum;

    @ExcelProperty("工序")
    private String workProcedure;

    @ExcelProperty("工序序号")
    private Integer serialNum;

    @ExcelProperty("前道工序")
    private Integer previousProcess;


    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(name, "工艺路线名称不能为空");
        ParamHelper.notBlank(materialCode, "物料编码不能为空");
        ParamHelper.notBlank(stepNum, "工序数不能为空");
        ParamHelper.notBlank(workProcedure, "工序不能为空");
        ParamHelper.nonNull(serialNum, "工序序号不能为空");
        ParamHelper.nonNull(previousProcess, "前道工序不能为空");
    }
}
