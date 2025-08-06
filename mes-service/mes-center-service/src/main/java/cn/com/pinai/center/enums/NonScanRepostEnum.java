package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum NonScanRepostEnum {

    NEED_NON_SCAN_REPORT("1", "需要非扫码报工"),
    NOT_NEED_NON_SCAN_REPORT("0", "不需要非扫码报工");

    private final String code;
    private final String desc;
}
