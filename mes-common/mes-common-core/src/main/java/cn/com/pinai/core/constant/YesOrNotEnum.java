package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 是否枚举
 * 审查
 *
 * @author pinai
 * @date 2021/12/28
 */
@Getter
@AllArgsConstructor
public enum YesOrNotEnum {
    YES("1", "是"),
    NOT("0", "否");

    private String status;

    private String desc;

    public static YesOrNotEnum getEnumByStatus(String status) {
        for (YesOrNotEnum reviewEnum : YesOrNotEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(String status) {
        YesOrNotEnum statusEnum = getEnumByStatus(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
