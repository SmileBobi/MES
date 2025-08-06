package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 物料产品批次表
* </p>
*
* @author pinai
* @since 2023-05-25 17:26:41
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class MaterialBatchEntity extends ObjectEntity {


    private Long id;

    /**
     * 物料编码
     */
    private String code;

    /**
     * 物料名称
     */
    private String name;

    /**
     * 批次数
     */
    private Integer batchNum;

    /**
     * 批次1名称
     */
    private String batch1Name;

    /**
     * 批次2名称
     */
    private String batch2Name;

    /**
     * 批次3名称
     */
    private String batch3Name;

    /**
     * 批次4名称
     */
    private String batch4Name;

    /**
     * 扣除方式(投料：release，投料标签：releaseLabel）
     */
    private String deductType;

    /**
     * 是否停机清料(1:OK,0:NG)
     */
    private String isShutdown;

    /**
     * 点位数
     */
    private Integer dotNumber;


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