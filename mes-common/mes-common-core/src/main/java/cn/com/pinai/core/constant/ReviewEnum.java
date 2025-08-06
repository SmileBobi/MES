package cn.com.pinai.core.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 审查
 *
 * @author pinai
 * @date 2021/12/28
 */
@Getter
@AllArgsConstructor
public enum ReviewEnum {
    REVIEW("00", "审核"),
    AGAINST_REVIEW("10", "反审核");

    private String type;

    private String desc;

    public static ReviewEnum getEnumByType(String type) {
        for (ReviewEnum reviewEnum : ReviewEnum.values()) {
            if (reviewEnum.getType().equals(type)) {
                return reviewEnum;
            }
        }
        return null;
    }
}
