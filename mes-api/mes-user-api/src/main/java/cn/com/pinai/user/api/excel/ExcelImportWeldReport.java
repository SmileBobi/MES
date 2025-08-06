package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import cn.com.pinai.user.enums.OkNgEnum;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入焊接报工
 *
 * @author sw
 * @date 2022/9/01
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportWeldReport extends ImportRequest {

    @ExcelProperty(value = "订单编号")
    private String orderId;

    @ExcelProperty(value = "模具编号")
    private String abrasivesCode;

    @ExcelProperty(value = "物料编号")
    private String materialCode;

    @ExcelProperty(value = "产品序列号")
    private String materialProductionCode;

    @ExcelProperty(value = "设备编码")
    private String equipmentId;

    @ExcelProperty(value = "原材料批次号1")
    private String tcoLot1;

    @ExcelProperty(value = "原材料批次号2")
    private String tcoLot2;

    @ExcelProperty(value = "原材料批次号3")
    private String tcoLot3;

    @ExcelProperty(value = "原材料批次号4")
    private String tcoLot4;

    /**
     * 报工结果
     */
    @ExcelIgnore
    private Integer result = OkNgEnum.OK.getCode();

    /**
     * 报工类型
     */
    @ExcelIgnore
    private String reportType = "1001";

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(orderId, "订单编号不能为空");
        ParamHelper.notBlank(abrasivesCode, "模具编号不能为空");
        ParamHelper.notBlank(materialCode, "物料编号不能为空");
        ParamHelper.notBlank(materialProductionCode, "产品序列号不能为空");
        ParamHelper.notBlank(equipmentId, "设备编码不能为空");
//        OrderCheckEnum orderCheckEnum = OrderCheckEnum.getEnumByCode(materialProductionCode,materialCode);
//        ParamHelper.nonNull(orderCheckEnum, "订单的产品编码与二维码不匹配,请检查选择的生产订单!");
        ParamHelper.notBlank(tcoLot1, "原材料批次号1不能为空");
    }
}
