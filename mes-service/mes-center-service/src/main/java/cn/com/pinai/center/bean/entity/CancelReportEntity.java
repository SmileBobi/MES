package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CancelReportEntity extends ObjectEntity {

    private MaterialProduceReportEntity reportInfo;

    private MaterialProductEntity materialProduct;

    private ProductionOrderEntity productionOrderEntity;

    private List<MaterialProduceReportEntity> oldReportList;

}
