package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 报工锁定校验枚举
 *
 * @author SW
 * @date 2022/4/13
 */
@Getter
@AllArgsConstructor
public enum ReportLockStateEnum {
    LOCKED(1, "已锁定"),
    NOT_LOCK(0,"未锁定");

    private Integer state;

    private String desc;

    public static ReportLockStateEnum getEnumByState(Integer state) {
        for (ReportLockStateEnum reportLockStateEnum : ReportLockStateEnum.values()) {
            if (reportLockStateEnum.getState().equals(state)) {
                return reportLockStateEnum;
            }
        }
        return null;
    }
}
