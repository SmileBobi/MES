package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * excel导入物料清单
 *
 * @author sw
 * @date 2023/05/30
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportMaterialBill extends ImportRequest {

    @ExcelProperty(value = "物料编码")
    private String materialCode;

    @ExcelProperty(value = "TCO物料编码")
    private String tcoMaterialCode;

    @ExcelProperty(value = "单位")
    private String company;

    @ExcelProperty(value = "用量")
    private BigDecimal dosage;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(materialCode, "物料编码不能为空");
        ParamHelper.notBlank(tcoMaterialCode, "TCO物料编码不能为空");
        ParamHelper.notBlank(company, "单位不能为空");
        ParamHelper.isTrue(dosage.compareTo(BigDecimal.ZERO) > 0, "用量需大于0");
    }
}
