package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.BaseTimeIntervalEntity;
import lombok.Data;

/**
 * @author sw
 * @date 2022/3/23 11:29
 */
@Data
public class ProcedureYieldQueryEntity extends BaseTimeIntervalEntity {

    private String machineTypeId;

    private String procedureCode;
}
