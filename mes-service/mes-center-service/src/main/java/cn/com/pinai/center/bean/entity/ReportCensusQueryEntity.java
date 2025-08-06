package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.BaseTimeIntervalEntity;
import lombok.Data;

import java.util.Date;

/**
 * @author sw
 * @date 2022/3/23 17:49
 */
@Data
public class ReportCensusQueryEntity extends BaseTimeIntervalEntity {

    private String equipmentId;

    private String reportType;

    private String machineTypeId;
}
