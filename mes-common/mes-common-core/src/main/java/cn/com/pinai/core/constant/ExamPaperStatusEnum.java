package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 试卷状态枚举
 *
 * @author ljz
 * @date 2024/10/15
 */
@Getter
@AllArgsConstructor
public enum ExamPaperStatusEnum {
    CREATED("1", "已创建"),
    ISSUED_ROLL("2", "已发卷"),
    ALREADY_COLLECTED("3", "已收卷");

    private String status;

    private String desc;

    public static ExamPaperStatusEnum getEnumByStatus(String status) {
        for (ExamPaperStatusEnum reviewEnum : ExamPaperStatusEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(String status) {
        ExamPaperStatusEnum statusEnum = getEnumByStatus(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
