package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.BaseTimeIntervalEntity;
import lombok.Data;

/**
 * @author sw
 * @date 2022/4/27 11:29
 */
@Data
public class ProductionErrorCensusEntity extends BaseTimeIntervalEntity {

    private String machineTypeId;

}
