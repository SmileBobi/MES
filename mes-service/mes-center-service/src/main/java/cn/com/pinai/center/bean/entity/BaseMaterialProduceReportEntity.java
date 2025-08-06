package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

import java.util.Date;

@Data
public class BaseMaterialProduceReportEntity extends ObjectEntity {

    private String materialProductionCode;

    private String materialProductionCodeAuxiliary;

    private String equipmentId;

    private Integer reportLock;

    private Integer result;

    private String operationType;

    private String reportType;


    private String extraInfo;

    private String errorCode;

    private String operationUser;

    private Date operationTime;

    private String tcoLot;

}
