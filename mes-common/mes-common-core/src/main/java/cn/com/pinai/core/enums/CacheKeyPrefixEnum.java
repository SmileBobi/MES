package cn.com.pinai.core.enums;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CacheKeyPrefixEnum {

    USER_INFO("userInfo"),
    USER_NAME_HANDLER("username"),
    ORDER_LATEST_STAT("orderLatestStat"),
    GAUGE_CODE("gaugeCode"),
    PROCESS_ROUTE_IDENTITY("processRouteIdentity"),
    TCO_LOT("tcoLot"),;

    private String prefix;

    public String getCacheKey(String key) {
        return this.getPrefix() + StrUtil.COLON + key;
    }

}
