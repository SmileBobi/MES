package cn.com.pinai.cache;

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
    TCO_LOT("tcoLot"),
    SERIAL_NUM("serialNum"),
    POINT_INFO("pointInfo"),;

    private String prefix;

    public String getCacheKey(String key) {
        return this.getPrefix() + StrUtil.COLON + key;
    }

}
