package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
public class MaterialEntity extends ObjectEntity {

    private Long id;
    /**
     * 物料编码
     */
    private String code;
    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer billState;
    /**
     * 物料名称
     */
    private String name;
    /**
     * 规格
     */
    private String norms;
    /**
     * 原料标记
     */
    private String sign;
    /**
     * 物料类型
     */
    private String type;
    /**
     * 物料组
     */
    private String materialGroup;
    /**
     * 物料来源
     */
    private String source;
    /**
     * 基本单位
     */
    private String company;
    /**
     * 仓库
     */
    private String warehouse;
    /**
     * ABC分类
     */
    private String classify;
    /**
     * 是否专案
     */
    private String isProject;
    /**
     * 是否锁定(1:锁定，0：未锁定)
     */
    private String isLock;
    /**
     * 是否采用证书限制（1：采用，0：未采用）
     */
    private String isLimit;
    /**
     * 创建时间
     */
    protected Date createTime;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "checkUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String checkUser;

    protected Date checkTime;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String updateUser;

    private Integer cuNum;

    /**
     * 原料满箱数
     */
    private Integer packageNum;
}
