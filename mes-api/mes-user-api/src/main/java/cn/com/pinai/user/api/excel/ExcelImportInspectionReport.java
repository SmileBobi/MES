package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import cn.com.pinai.user.enums.OkNgEnum;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入总检报工
 *
 * @author sw
 * @date 2022/9/01
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportInspectionReport extends ImportRequest {

    @ExcelProperty(value = "操作类型")
    private String operationType;

    @ExcelProperty(value = "设备编号")
    private String equipmentId;

    @ExcelProperty(value = "序列号")
    private String materialProductionCode;

    @ExcelProperty(value = "结果（OK/NG）")
    private String resultDescr;

//    @ExcelIgnore
//    private Integer result = OkNgEnum.getEnumByDescr(resultDescr).getCode();

    @ExcelIgnore
    private String reportType = "1006";

    @Override
    public void checkInput() {
        super.checkInput();
        CCDOperationTypeEnum enumByType = CCDOperationTypeEnum.getEnumByDesc(this.operationType);
        ParamHelper.nonNull(enumByType, "总检报工类型不合法,请填初判或者复判！");
        ParamHelper.notBlank(equipmentId, "设备编号不能为空");
        ParamHelper.notBlank(materialProductionCode, "序列号不能为空");
        OkNgEnum enumByCode = OkNgEnum.getEnumByDescr(this.resultDescr);
        ParamHelper.nonNull(enumByCode, "总检报工结果不合法,请填OK或者NG");
    }
}
