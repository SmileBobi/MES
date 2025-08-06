package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import cn.com.pinai.user.enums.OkNgEnum;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入电阻报工
 *
 * @author sw
 * @date 2022/9/01
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportResistanceReport extends ImportRequest {

    @ExcelProperty(value = "设备编号")
    private String equipment;

    @ExcelProperty(value = "序列号")
    private String sequence;

    @ExcelProperty(value = "副序列号")
    private String sequenceAuxiliary;

    @ExcelProperty(value = "结果")
    private String result;

    @ExcelProperty(value = "电阻一阻值")
    private Double resistance1;

    @ExcelProperty(value = "电阻一上限")
    private Double upperLimit1;

    @ExcelProperty(value = "电阻一下限")
    private Double lowerLimit1;

    @ExcelProperty(value = "电阻一差值")
    private Double difference1;

    @ExcelProperty(value = "电阻二阻值")
    private Double resistance2;

    @ExcelProperty(value = "电阻二上限")
    private Double upperLimit2;

    @ExcelProperty(value = "电阻二下限")
    private Double lowerLimit2;

    @ExcelProperty(value = "电阻二差值")
    private Double difference2;

    @ExcelProperty(value = "电阻三阻值")
    private Double resistance3;

    @ExcelProperty(value = "电阻三上限")
    private Double upperLimit3;

    @ExcelProperty(value = "电阻三下限")
    private Double lowerLimit3;

    @ExcelProperty(value = "电阻三差值")
    private Double difference3;

    @ExcelProperty(value = "电阻四阻值")
    private Double resistance4;

    @ExcelProperty(value = "电阻四上限")
    private Double upperLimit4;

    @ExcelProperty(value = "电阻四下限")
    private Double lowerLimit4;

    @ExcelProperty(value = "电阻四差值")
    private Double difference4;

    @ExcelProperty(value = "电阻五阻值")
    private Double resistance5;

    @ExcelProperty(value = "电阻五上限")
    private Double upperLimit5;

    @ExcelProperty(value = "电阻五下限")
    private Double lowerLimit5;

    @ExcelProperty(value = "电阻五差值")
    private Double difference5;

    @ExcelProperty(value = "电阻六阻值")
    private Double resistance6;

    @ExcelProperty(value = "电阻六上限")
    private Double upperLimit6;

    @ExcelProperty(value = "电阻六下限")
    private Double lowerLimit6;

    @ExcelProperty(value = "电阻六差值")
    private Double difference6;

    @ExcelProperty(value = "电阻七阻值")
    private Double resistance7;

    @ExcelProperty(value = "电阻七上限")
    private Double upperLimit7;

    @ExcelProperty(value = "电阻七下限")
    private Double lowerLimit7;

    @ExcelProperty(value = "电阻七差值")
    private Double difference7;

    @ExcelProperty(value = "电阻八阻值")
    private Double resistance8;

    @ExcelProperty(value = "电阻八上限")
    private Double upperLimit8;

    @ExcelProperty(value = "电阻八下限")
    private Double lowerLimit8;

    @ExcelProperty(value = "电阻八差值")
    private Double difference8;

    @ExcelProperty(value = "电阻九阻值")
    private Double resistance9;

    @ExcelProperty(value = "电阻九上限")
    private Double upperLimit9;

    @ExcelProperty(value = "电阻九下限")
    private Double lowerLimit9;

    @ExcelProperty(value = "电阻九差值")
    private Double difference9;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(equipment, "设备编号不能为空");
        ParamHelper.notBlank(sequence, "序列号不能为空");
        OkNgEnum enumByCode = OkNgEnum.getEnumByDescr(this.result);
        ParamHelper.nonNull(enumByCode, "电阻报工结果不合法，请填OK或者NG！");
        ParamHelper.nonNull(resistance1, "电阻一阻值不能为空");
        ParamHelper.nonNull(upperLimit1, "电阻一上限不能为空");
        ParamHelper.nonNull(lowerLimit1, "电阻一下限不能为空");
    }
}
