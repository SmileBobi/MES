package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 审核状态枚举
 * 审查
 *
 * @author pinai
 * @date 2021/12/28
 */
@Getter
@AllArgsConstructor
public enum ReviewStatusEnum {
    SUCCEED(1, "已审核"),
    FAIL(2, "未审核");

    private Integer status;

    private String desc;

    public static ReviewStatusEnum getEnumByStatus(Integer status) {
        for (ReviewStatusEnum reviewEnum : ReviewStatusEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(Integer status) {
        ReviewStatusEnum statusEnum = getEnumByStatus(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
