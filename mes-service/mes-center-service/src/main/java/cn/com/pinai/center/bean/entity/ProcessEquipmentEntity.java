package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class ProcessEquipmentEntity implements Serializable {

    private String equipmentCode;

    private String equipmentName;

    private String productionLineId;

    private String productionLineName;

}
