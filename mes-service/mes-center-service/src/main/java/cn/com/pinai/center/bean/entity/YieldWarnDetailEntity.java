package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/2/8 10:02
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class YieldWarnDetailEntity extends ObjectEntity {

    private String id;
    private String warnId;
    private String materialProductionCode;
    private String equipmentId;
    private String gaugeId;
    private String result;
    private Date reportTime;
}
