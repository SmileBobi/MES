package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReportEntity extends ObjectEntity {

    private MaterialProduceReportEntity currentReport;

    private ProcessEquipmentEntity equipmentInfo;

    private ProductionOrderEntity productionOrder;

    private List<ProcessEntity> workProcedureList;

    private ProcessEntity currentProcedure;

    private List<MaterialProduceReportEntity> oldReportList;

    private PackageRecordsEntity packageRecordsEntity;
    /**语音提示*/
    private Integer voiceNumber;

    private Boolean pressFitGenerateResult;

}
