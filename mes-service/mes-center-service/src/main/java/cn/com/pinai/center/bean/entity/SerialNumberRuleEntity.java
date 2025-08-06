package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 序列号编码规则表
* </p>
*
* @author pinai
* @since 2023-05-30 09:23:14
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class SerialNumberRuleEntity extends ObjectEntity {


    private Long id;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 编码规则
     */
    private String rule;

    /**
     * 索引
     */
    private Integer codeIndex;

    /**
     * 条码位数
     */
    private Integer digit;

    /**
     * 机种代码
     */
    private String machineTypeCode;

    /**
     *BusBar厂商代码
     */
    private String busBarCode;

    /**
     *Flex厂商代码
     */
    private String flexCode;

    /**
     *Tco厂商代码
     */
    private String tcoCode;

    /**
     *Rev信息
     */
    private String revInformation;

    /**
     *生产日期
     */
    private String productTime;

    /**
     *生产线体班别
     */
    private String lineClass;

    /**
     *流水号位数
     */
    private Integer serialNumberDigit;

    /**
     *编码顺序/种类
     */
    private String encodingType;

    private String encodingTypeDesc;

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

}