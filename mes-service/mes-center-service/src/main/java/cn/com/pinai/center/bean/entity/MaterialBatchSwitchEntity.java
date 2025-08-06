package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.req.CommonRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class MaterialBatchSwitchEntity extends CommonRequest {

    private Integer type;

    private String OldBatchValue;

    private String newBatchValue;

    private String materialCode;

    private String equipment;

    private String productionLineId;

}