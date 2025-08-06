package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import cn.com.pinai.user.enums.LaserReportTypeEnum;
import cn.com.pinai.user.enums.OkNgEnum;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入ccd报工
 *
 * @author sw
 * @date 2022/9/01
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportLaserReport extends ImportRequest {

    @ExcelIgnore
    private String laserReportType = LaserReportTypeEnum.PRODUCTION_CODE.getType();

    @ExcelProperty(value = "磨具编号")
    private String abrasivesCode;

    @ExcelProperty(value = "设备编号")
    private String equipmentId;

    @ExcelProperty(value = "序列号")
    private String materialProductionCode;

    @ExcelIgnore
    private Integer result = OkNgEnum.OK.getCode();

    @ExcelIgnore
    private String reportType = "1005";

    @Override
    public void checkInput() {
        super.checkInput();
        LaserReportTypeEnum enumByType = LaserReportTypeEnum.getEnumByType(this.laserReportType);
        ParamHelper.nonNull(enumByType, "激光焊接报工类型不合法，治具报工：fixture，序列号报工：productionCode");
        ParamHelper.notBlank(equipmentId, "设备编号不能为空");
    }
}
