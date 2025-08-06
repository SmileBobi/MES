package cn.com.pinai.service.batch;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum BatchTypeEnum {
    MACHINE_TYPE("machineType"),
    USER("user"),
    WORK_SHOP("workShop"),
    PRODUCTION_LINE("productionLine"),
    EQUIPMENT("equipment"),
    PRODUCTION_ORDER("productionOrder"),
    GAUGE("gauge"),
    PACKAGE_TRANSFER("packageTransfer"),
    TCO_GAUGE("tcoGauge"),
    CERTIFICATE("certificate"),
    STATUS("status"),
    TCO_RESISTANCE("tcoResistance")
    ;

    private String type;


    public static BatchTypeEnum getEnumByType(String type) {
        for (BatchTypeEnum deviceTypeEnum : BatchTypeEnum.values()) {
            if (deviceTypeEnum.type.equals(type)) {
                return deviceTypeEnum;
            }
        }
        return null;
    }

}
