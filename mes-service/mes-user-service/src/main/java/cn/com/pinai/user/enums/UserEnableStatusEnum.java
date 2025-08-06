package cn.com.pinai.user.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum UserEnableStatusEnum {

    COMMON("00", "正常"),
    DISABLE("10", "禁用"),
    LOCKED("20", "锁定");

    private String status;
    private String desc;

}
