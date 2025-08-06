package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel(value = "焊接前报工入参")
public class WeldBeforeReportEntity extends ObjectEntity {

    private String orderId;

    private String abrasivesCode;

    private String gaugeCode;

    private String materialCode;

    private Integer pointInfo;

    private String tcoLot;

    private String position;

    private Integer pointsNum;

    private String materialProductionCode;

    private String equipmentId;

    private Boolean isTcoLotCheck;
}
