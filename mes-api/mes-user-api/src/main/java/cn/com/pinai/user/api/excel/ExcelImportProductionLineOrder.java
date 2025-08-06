package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.constant.OrderTypeEnum;
import cn.com.pinai.core.helper.ParamHelper;
import cn.com.pinai.core.helper.RegularHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入生产线
 *
 * @author pinai
 * @date 2021/12/23
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportProductionLineOrder extends ImportRequest {

    @ExcelProperty(value = "凭证编号")
    private String orderId;

    @ExcelProperty(value = "参考编号")
    private String parentOrderId;

    @ExcelProperty(value = "订单类别")
    private String orderType;

    @ExcelProperty("工作中心名称")
    private String workCenterName;

    @ExcelProperty("单位")
    private String unit;

    @ExcelProperty("机种名称")
    private String machineTypeId;

    @ExcelProperty("物料编号")
    private String materialCode;

    @ExcelProperty("凭证日期")
    @DateTimeFormat("yyyy-MM-dd")
    private String certificateTime;

    @ExcelProperty("计划数")
    private Integer plannedQuantity;

    @ExcelProperty("放宽量")
    private String relaxationQuantity;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(orderId, "凭证编号不能为空");
        ParamHelper.notBlank(parentOrderId, "参考编号不能为空");
        ParamHelper.notBlank(workCenterName, "工作中心名称不能为空");
        ParamHelper.notBlank(unit, "单位不能为空");
        ParamHelper.notBlank(materialCode, "物料标号不能为空");
        ParamHelper.nonNull(plannedQuantity, "计划数不能为空");
        ParamHelper.nonNull(certificateTime, "凭证日期不能为空");
        ParamHelper.nonNull(machineTypeId, "机种名称不能为空");
        OrderTypeEnum type = OrderTypeEnum.getEnumByDesc(this.orderType);
        ParamHelper.nonNull(type, "订单类别不符合要求");
        ParamHelper.isTrue(RegularHelper.checkNotNegtiveInteger(String.valueOf(this.relaxationQuantity)), "放宽量错误,必须为非负整数");
        ParamHelper.isTrue(RegularHelper.checkNumberInteger(String.valueOf(this.relaxationQuantity)), "放宽量错误,必须为非负整数");
    }
}
