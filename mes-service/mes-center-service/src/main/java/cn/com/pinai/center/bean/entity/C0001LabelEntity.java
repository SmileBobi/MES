package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class C0001LabelEntity extends ObjectEntity {

    private Integer id;

    /**
     * 标签类别(1：内箱：金属，2：内箱：金属+PI，3：外箱)
     */
    private String labelType;

    /**
     * partNo
     */
    private String partNo;

    /**
     * from
     */
    private String origin;

    /**
     * to
     */
    private String destination;

    /**
     * 厂内料号
     */
    private String factoryMaterialNumber;

    /**
     * 客户料号
     */
    private String customMaterialNumber;

    /**
     * 标签日期
     */
    private Date labelDate;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 流水号
     */
    private String serialNumber;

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
