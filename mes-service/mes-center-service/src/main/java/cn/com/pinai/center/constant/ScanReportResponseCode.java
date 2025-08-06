package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum ScanReportResponseCode implements ResponseCode {


    PACKAGE_CAPACITY_IS_NOT_CORRECT("本次报工箱号的满箱数与之前的报工数据不一致", 0),
    FULL_PACKAGE("该箱号已满箱，请结束报工切换箱号", 0),
    MATERIAL_NOT_SAME("不允许同一箱中出现不同的物料编码", 0),
    PACKAGE_NOT_EXIST("该箱号不存在，请检查！", 0),;


    ScanReportResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.REPORT.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
