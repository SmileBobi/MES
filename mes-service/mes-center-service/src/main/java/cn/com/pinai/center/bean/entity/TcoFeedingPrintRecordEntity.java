package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class TcoFeedingPrintRecordEntity extends ObjectEntity {

    private Integer id;

    /**
     * 成品料号
     */
    private String finishedProductMaterialCode;
    /**
     * TCO料号
     */
    private String shipmentItemNo;
    /**
     * 铜片类别
     */
    private String copperPlateModel;
    /**
     * 日期
     */
    private Date printTime;
    /**
     * 班次
     */
    private String classes;
    /**
     * 数量
     */
    private Integer count;
    /**
     * 原材料批次号
     */
    private String materialCode;
    /**
     * 二维码
     */
    private String qrCode;
    /**
     * 剩余数量
     */
    private Integer residueCount;
    /**
     * 已消耗数量
     */
    private Integer deductionOfRemainingQuantity;
    /**
     * 打印次数
     */
    private Integer number;

    /**
     * 投料id
     */
    private Integer feedingId;

    /**
     * 是否结转（1:是，0：否）
     */
    private String isForward;
    /**
     * 摆放数量
     */
    private Integer swingCount;

    /**
     * NG数量
     */
    private Integer ngCount;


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
