package cn.com.pinai.center.bean.entity;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
public class ProduceNgYieldQueryEntity implements Serializable {

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Integer result;

    private String procedureId;

    private String machineTypeId;

}
