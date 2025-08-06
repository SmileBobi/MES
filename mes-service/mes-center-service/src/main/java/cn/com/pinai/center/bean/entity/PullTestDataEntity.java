package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class PullTestDataEntity extends ObjectEntity {

    private Long id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 制造站别/工序编码
     */
    private String produceCode;

    /**
     * 制造站别/工序
     */
    private String produce;

    /**
     * 拉力标准
     */
    private String standard;

    /**
     * 标准名称
     */
    private String standardName;

    /**
     * 规格
     */
    private Double norms;

    /**
     * 规格上限
     */
    private Double normsUpperLimit;

    /**
     * 规格中心
     */
    private Double normsCore;

    /**
     * 规格下限
     */
    private Double normsLowerLimit;

    /**
     * 生产单位
     */
    private String productionUnit;

    /**
     * 机器编号
     */
    private String machineNumber;

    /**
     * 检验员
     */
    private String inspector;

    /**
     * 抽样数量
     */
    private Integer samplingQuantity;

    /**
     * 点位数
     */
    private Integer pointNumber;

    /**
     * 测试值
     */
    private Double testValue;

    /**
     * 最大值
     */
    private Double maxValue;

    /**
     * 最小值
     */
    private Double minValue;
    /**
     * 求和值
     */
    private Double sumValue;
    /**
     * 平均值
     */
    private Double averageValue;
    /**
     * 最大值与最小值的差值
     */
    private Double rValue;
    /**
     * 日期
     */
    private Date dateStr;
    /**
     * 时间
     */
    private String timeStr;
    /**
     * 类别
     */
    private String category;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUser;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUser;

}
