package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 传输CCD点位图片数据
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CCDPointDataEntity extends ObjectEntity {


    private Integer id;

    /**
     * 订单id
     */
    private String orderId;

    /**
     * 序列号
     */
    private String materialProductionCode;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 点位
     */
    private Integer pointId;

    /**
     * 替换前图片地址
     */
    private String replaceBeforeUrl;

    /**
     * 替换后图片地址
     */
    private String replaceAfterUrl;

    /**
     * 图片判断结果(1-OK,0-NG)
     */
    private Integer result;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUserName;

}