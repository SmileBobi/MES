package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 箱号编码状态枚举
 *
 * @author ljz
 * @date 2022/08/17
 */
@Getter
@AllArgsConstructor
public enum BoxNumberStatusEnum {
    STANDARD(1, "标准"),
    TAILBOX(2, "尾箱");

    private Integer status;

    private String desc;

    public static BoxNumberStatusEnum getEnumByStatus(Integer status) {
        for (BoxNumberStatusEnum reviewEnum : BoxNumberStatusEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(Integer status) {
        BoxNumberStatusEnum statusEnum = getEnumByStatus(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
