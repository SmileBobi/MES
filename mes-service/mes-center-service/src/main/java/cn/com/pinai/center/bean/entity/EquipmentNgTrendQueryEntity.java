package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class EquipmentNgTrendQueryEntity {

    private List<String> equipmentNgTrend;

    private String machineTypeId;

    private LocalDateTime statisticsStartTime;
}
