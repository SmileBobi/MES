package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationEntity;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * <p>
 * 报工锁定表
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ReportLockEntity extends ObjectEntity {


    private Long id;

    /**
     * 物料产品编码 / 产品序列号
     */
    private String materialProductionCode;
}
