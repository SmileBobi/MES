package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import cn.com.pinai.user.enums.OkNgEnum;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * excel导入吸塑盒报工
 *
 * @author sw
 * @date 2023/6/26
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportBlisterBoxReport extends ImportRequest {

    @ApiModelProperty(value = "原材料批次")
    @NotBlank(message = "原材料批次不能为空")
    @NotNull(message = "原材料批次不能为空")
    @ExcelProperty(value = "原材料批次")
    private String rawMaterialBatch;

    @ApiModelProperty(value = "设备ID")
    @NotBlank(message = "设备ID不能为空")
    @NotNull(message = "设备ID不能为空")
    @ExcelProperty(value = "设备ID")
    private String equipmentId;

    @ApiModelProperty(value = "电阻值上限")
    @NotNull(message = "电阻值上限不能为空")
    @ExcelProperty(value = "电阻值上限")
    private Double resistanceUpperLimit;

    @ApiModelProperty(value = "电阻值下限")
    @NotNull(message = "电阻值下限不能为空")
    @ExcelProperty(value = "电阻值下限")
    private Double resistanceLowerLimit;

    @ApiModelProperty(value = "电阻值")
    @NotNull(message = "电阻值不能为空")
    @ExcelProperty(value = "电阻值")
    private Double resistance;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    @NotNull(message = "报工结果不能为空")
    @ExcelProperty(value = "结果")
    private String result;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(rawMaterialBatch, "原材料批次不能为空");
        ParamHelper.notBlank(equipmentId, "设备ID不能为空");
        ParamHelper.nonNull(resistanceUpperLimit, "电阻值上限不能为空");
        ParamHelper.nonNull(resistanceLowerLimit, "电阻值下限不能为空");
        ParamHelper.nonNull(resistance, "电阻值不能为空");
        OkNgEnum enumByCode = OkNgEnum.getEnumByDescr(this.result);
        ParamHelper.nonNull(enumByCode, "吸塑盒报工结果不合法,请填OK或者NG");

    }
}
