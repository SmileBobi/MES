package cn.com.pinai.core.helper;

import cn.hutool.core.util.StrUtil;

public class StringUtils {

    public static String toString(Object value) {
        return value == null ? StrUtil.EMPTY : String.valueOf(value);
    }

}
