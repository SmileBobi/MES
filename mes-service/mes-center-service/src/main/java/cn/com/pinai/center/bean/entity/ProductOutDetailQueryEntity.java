package cn.com.pinai.center.bean.entity;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@Builder
public class ProductOutDetailQueryEntity implements Serializable {

    private Date startTime;

    private Date endTime;

    private String productionLineId;

    private String procedureId;

    private String machineTypeId;

}
