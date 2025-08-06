package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 确认状态枚举
 * 确认
 *
 * @author ljzhong
 * @date 2022/10/17
 */
@Getter
@AllArgsConstructor
public enum ConfirmStatusEnum {
    SUCCEED(1, "已确认"),
    FAIL(2, "未确认");

    private Integer status;

    private String desc;

    public static ConfirmStatusEnum getEnumByStatus(Integer status) {
        for (ConfirmStatusEnum reviewEnum : ConfirmStatusEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(Integer status) {
        ConfirmStatusEnum statusEnum = getEnumByStatus(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
