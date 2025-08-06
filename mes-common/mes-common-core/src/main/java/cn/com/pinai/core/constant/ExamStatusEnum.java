package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 考试状态枚举
 *
 * @author ljz
 * @date 2024/10/15
 */
@Getter
@AllArgsConstructor
public enum ExamStatusEnum {
    NOT_STARTED("1", "未开始"),
    IN_PROGRESS("2", "进行中"),
    SUBMITTED("3", "已交卷");

    private String status;

    private String desc;

    public static ExamStatusEnum getEnumByStatus(String status) {
        for (ExamStatusEnum reviewEnum : ExamStatusEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(String status) {
        ExamStatusEnum statusEnum = getEnumByStatus(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
