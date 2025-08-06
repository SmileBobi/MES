package cn.com.pinai.center.bean.entity;

import lombok.Data;

@Data
public class SolderPadInspectionReportEntity extends BaseMaterialProduceReportEntity{

    private String operationType;

    private String point;

    private Integer reportCount;

}
