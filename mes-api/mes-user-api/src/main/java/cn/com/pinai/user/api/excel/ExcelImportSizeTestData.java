package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * excel导入物料
 *
 * @author sw
 * @date 2021/12/30
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportSizeTestData extends ImportRequest {

    @ExcelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ExcelProperty(value = "制造站别/工序")
    private String produce;

    @ExcelProperty(value = "尺寸标准")
    private String standard;

    @ExcelProperty(value = "测试值")
    private Double testValue;

    @ExcelProperty(value = "测试时间")
    private Date testTime;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(materialCode, "物料编码不能为空");
        ParamHelper.notBlank(produce, "制造站别不能为空");
        ParamHelper.notBlank(standard, "尺寸标准不能为空");
        ParamHelper.nonNull(testValue, "测试值不能为空");
        ParamHelper.nonNull(testTime, "测试时间不能为空");
    }
}
