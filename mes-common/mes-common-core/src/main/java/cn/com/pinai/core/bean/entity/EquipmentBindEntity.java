package cn.com.pinai.core.bean.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class EquipmentBindEntity implements Serializable {
    private String equipmentId;

    private String equipmentName;

    private String productionLineId;

    private String productionLineName;

    private String operationId;
}
