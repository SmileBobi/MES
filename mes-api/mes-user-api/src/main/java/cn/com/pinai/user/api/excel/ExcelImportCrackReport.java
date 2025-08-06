package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import cn.com.pinai.user.enums.OkNgEnum;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入c开裂检测报工
 *
 * @author sw
 * @date 2023/8/29
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportCrackReport extends ImportRequest {

    @ExcelProperty(value = "操作类型")
    private String operationType;

    @ExcelProperty(value = "设备编号")
    private String equipment;

    @ExcelProperty(value = "产品序列号")
    private String sequence;

    @ExcelProperty(value = "结果")
    private String result;

    @Override
    public void checkInput() {
        super.checkInput();
        CCDOperationTypeEnum enumByType = CCDOperationTypeEnum.getEnumByDesc(this.operationType);
        ParamHelper.nonNull(enumByType, "开裂检测报工类型不合法,请填初判或者复判！");
        ParamHelper.notBlank(equipment, "设备编号不能为空");
        ParamHelper.notBlank(sequence, "序列号不能为空");
        OkNgEnum enumByCode = OkNgEnum.getEnumByDescr(this.result);
        ParamHelper.nonNull(enumByCode, "开裂检测报工结果不合法,请填OK或者NG");

    }
}
