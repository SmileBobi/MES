package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

@Data
public class MaterialPointEntity extends ObjectEntity {

    private Integer id;

    /**
     * 物料产品编码 / 产品序列号
     */
    private String materialProductionCode;

    /**
     * 报工结果【1-OK;0-NG】
     */
    private Integer result;

    /**
     * 操作类型【1-人工初判;2-人工复判;3-设备初判;4-设备复判】
     */
    private String operationType;

    /**
     * 点位
     */
    private String pointId;

    /**
     * 额外信息(点位信息、结果、图片路径)
     */
    private String extraInfo;

    /**
     * 报工总次数
     */
    private Integer reportCount;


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