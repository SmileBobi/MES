package cn.com.pinai.core.helper;

import cn.hutool.core.lang.UUID;

public class UuidHelper {

    public static String getSimpleUuid() {
        return UUID.randomUUID().toString(Boolean.TRUE);
    }

}
