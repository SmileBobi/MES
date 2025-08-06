package cn.com.pinai.core.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author linpl
 */

@Getter
@AllArgsConstructor
public enum BusinessResponseCode {
    USER("10"),
    PRODUCTION_ORDER("20"),
    EQUIPMENT("30"),
    BATCH("40"),
    WORKSHOP("50"),
    REPORT("60"),
    DAILY_STATISTICS("70"),
    GAUGE("80"),
    SYSTEM("90"),

    //TODO:WMS
    Label("10"),

    TcoFeeding("20");

    private String codePrefix;


}
