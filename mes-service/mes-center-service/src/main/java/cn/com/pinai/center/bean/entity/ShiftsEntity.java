package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class ShiftsEntity extends ObjectEntity {

    private Long id;

    /**
     * 日期
     */
    private Date shiftDate;

    /**
     * 班次类型 ('day' 表示白班，'night' 表示夜班)
     */
    private String shiftType;

    /**
     * 排班类型 ('marking' 表示喷码排班，'product' 表示生产排班)
     */
    private String shiftCategory;

    /**
     * 料号
     */
    private String materialCode;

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
