package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.exception.IllegalArgumentException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.ParamHelper;
import cn.com.pinai.user.enums.OkNgEnum;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

/**
 * excel导入包装报工数据
 *
 * @author sw
 * @date 2022/9/01
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportPackageReport extends ImportRequest {

    @ExcelProperty(value = "箱号")
    private String packageType;

    @ExcelProperty(value = "产品序列号")
    private String materialProductionCode;

    @ExcelProperty(value = "设备编码")
    private String equipmentId;

    /**
     * 报工结果
     */
    @ExcelIgnore
    private Integer result = OkNgEnum.OK.getCode();

    /**
     * 报工类型
     */
    @ExcelIgnore
    private String reportType = "1004";

    @ExcelProperty(value = "物料编码")
    private String materialCode;

    @ExcelProperty(value = "箱号编码")
    private String packageCode;

    @ExcelProperty(value = "满箱数")
    private Integer packageCapacity;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(packageType, "箱号不能为空");
        ParamHelper.notBlank(materialProductionCode, "产品序列号不能为空");
        ParamHelper.notBlank(equipmentId, "设备编码不能为空");
        ParamHelper.nonNull(materialCode, "物料编号不能为空");
        ParamHelper.notBlank(materialCode, "物料编号不能为空");
        if (StrUtil.isBlank(packageCode)) {
            Assert.isFalse(ObjectUtil.isNull(packageCapacity) || packageCapacity < 1, () -> new IllegalArgumentException("包装容量不能为空或小于0"));
        }
    }
}
