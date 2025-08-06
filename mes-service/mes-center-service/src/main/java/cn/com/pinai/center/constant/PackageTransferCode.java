package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum PackageTransferCode implements ResponseCode {

    REPORT_NOT_EXISTED("产品 %s 包装报工信息不存在", 1),
    PACKAGE_NEW_RECORDS_NOT_EXISTED("新箱号 %s 记录信息不存在", 1),
    PACKAGE_OLD_RECORDS_NOT_EXISTED("旧箱号 %s 记录信息不存在", 1),
    PACKAGE_COMPLETED("新箱号 %s 已经满箱 , 完成数量 %s", 2),
    MATERIAL_CODE_DISAFFINITY("新箱号的料号 %s 和旧箱号 %s 物料不一致", 2),
    PACKAGE_CODE_IDENTICAL("新箱号 %s 和旧箱号 %s 相同无需转移", 2),
    OLD_PACKAGE_TRANSFER_ERROR("旧箱号 %s 装箱数 -1 异常", 1),
    NEW_PACKAGE_TRANSFER_ERROR("新箱号 %s 装箱数 +1 异常", 1),
    TRANSFER_INFO_NOT_EXISTED("转箱 %s 信息为空", 1),
    TRANSFER_START_SUCCEED("转箱 %s  已审核，不能删除！", 1),
    TRANSFER_UPDATE_REPORT_CODE_ERROR("%s 转箱审核修改包装报工失败！", 1),
    TRANSFER_UPDATE_MATERIAL_PRODUCT_CODE_ERROR("%s 转箱审核修改物料产品失败！", 1),
    PACKAGE_DATE_ERROR("请选择同日期的箱号进行转移",0),
    ;

    PackageTransferCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.REPORT.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;
}
