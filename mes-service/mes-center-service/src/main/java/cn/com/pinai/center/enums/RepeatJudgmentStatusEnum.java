package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * CCD复判操作状态枚举
 *
 * @author pinai
 * @date 2022/2/24
 */
@Getter
@AllArgsConstructor
public enum RepeatJudgmentStatusEnum {
    ERROR_REPEAT_JUDGMENT(0, "未初判直接复判"),
    DEFAULT_REPEAT_JUDGMENT(1, "复判");

    private Integer status;

    private String desc;

    public static RepeatJudgmentStatusEnum getEnumByType(String type) {
        for (RepeatJudgmentStatusEnum repeatJudgmentStatusEnum : RepeatJudgmentStatusEnum.values()) {
            if (repeatJudgmentStatusEnum.getStatus().equals(type)) {
                return repeatJudgmentStatusEnum;
            }
        }
        return null;
    }
}
