package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

@Data
public class WorkProcedureWarningConfigEntity extends ObjectEntity {

    private Long id;

    /**
     * 预警时间间隔
     */
    private Integer warningTimeInterval;

    /**
     * 预警数量下限
     */
    private Integer warningLowLimit;


}
