package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.bean.api.entity.CCDImageDataEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class CrackReceiveDataEntity {

    private Integer operationType;

    private String equipment;

    private String sequence;

    private Integer result;

    private String errorCode;

    private Date operationTime;

    private String operationUser;

    private List<CCDImageDataEntity> imgList;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;
}
