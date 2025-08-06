package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class EquipmentOutputQueryEntity{

    private List<String> equipmentOutput;

    private String machineTypeId;

    private LocalDateTime shiftAStartTime;

    private LocalDateTime shiftAEndTime;

    private LocalDateTime shiftBStartTime;

    private LocalDateTime shiftBEndTime;

}
