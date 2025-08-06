package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class GaugeSheetEntity extends ObjectEntity {

    private Integer id;

    /**
     * 图纸编码
     */
    private String sheetCode;

    /**
     * 图纸名称
     */
    private String sheetName;

    /**
     * 上传地址
     */
    private String sheetFileAddress;

    /**
     * 原图纸名称
     */
    private String originalFileName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;

}
