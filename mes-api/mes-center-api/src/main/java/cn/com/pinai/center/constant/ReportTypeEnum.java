package cn.com.pinai.center.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ReportTypeEnum {

    SOLDERING(ReportTypeConstant.SOLDERING, "焊接汇报单"),
    CCD(ReportTypeConstant.CCD, "CCD汇报单"),
    RESISTOR(ReportTypeConstant.RESISTOR, "电阻汇报单"),
    PACK(ReportTypeConstant.PACK, "包装汇报单"),
    LASER(ReportTypeConstant.LASER, "激光焊接汇报单"),
    INSPECTION(ReportTypeConstant.INSPECTION, "总检汇报单"),
    APPEARANCE(ReportTypeConstant.APPEARANCE, "外观总检汇报单"),
    PRESS(ReportTypeConstant.PRESS, "压合汇报单"),
    CRACK(ReportTypeConstant.CRACK, "开裂检测汇报单"),
    NTC(ReportTypeConstant.NTC, "NTC汇报单"),
    CHIP(ReportTypeConstant.CHIP, "开胶汇报单"),
    SOLDER_PAD(ReportTypeConstant.SOLDER_PAD, "焊盘检验汇报单"),;

    private final String type;
    private final String desc;

    public static ReportTypeEnum getEnumByType(String type) {
        for (ReportTypeEnum reportTypeEnum : ReportTypeEnum.values()) {
            if (reportTypeEnum.getType().equals(type)) {
                return reportTypeEnum;
            }
        }
        return null;
    }
}
