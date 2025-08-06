package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class LabelPrintEntity extends ObjectEntity {

    private Integer id;

    private String batchCode;

    private String materialCode;

    private Integer count;

    private Date addTime;

    private String fullInspection;

    private String visualInspection;

    private String lineType;

    private String classes;

    private String gng;

    private Date feedingTime;

    private Integer feedingCount;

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

    private List<TcoFeedingEntity> feedingList;

}
