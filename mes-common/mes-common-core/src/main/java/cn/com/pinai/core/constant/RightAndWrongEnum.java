package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 对错枚举
 * 审查
 *
 * @author pinai
 * @date 2021/12/28
 */
@Getter
@AllArgsConstructor
public enum RightAndWrongEnum {
    RIGHT("1", "对"),
    WRONG("0", "错");

    private String status;

    private String desc;

    public static RightAndWrongEnum getEnumByStatus(String status) {
        for (RightAndWrongEnum reviewEnum : RightAndWrongEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(String status) {
        RightAndWrongEnum statusEnum = getEnumByStatus(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
