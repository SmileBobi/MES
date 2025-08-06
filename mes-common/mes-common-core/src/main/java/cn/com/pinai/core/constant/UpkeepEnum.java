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
public enum UpkeepEnum {
    SUCCEED(1, "正常"),
    FAIL(2, "保养中"),
    DISABLE(3, "已达上限"),
    TO_BE_MAINTAINED(4, "待保养"),
    TO_BE_REPAIRED(5, "待维修"),
    IN_MAINTENANCE(6, "维修中"),
    SCRAP(7, "报废");

    private Integer status;

    private String desc;

    public static UpkeepEnum getEnumByStatus(Integer status) {
        for (UpkeepEnum reviewEnum : UpkeepEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(Integer status) {
        UpkeepEnum statusEnum = getEnumByStatus(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
