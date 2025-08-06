package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 产品焊接报告实体
 *
 * @author linpl
 * @date 2022/01/15
 * @since 2022-01-15 10:50:23
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ProductWeldReportEntity extends BaseMaterialProduceReportEntity {


    /**
     * 订单编号
     */
    private String orderId;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 磨料磨具序列号
     */
    private String abrasivesCode;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;

    /**
     * 是否启用tcoLot校验
     */
    private Boolean isTcoLotCheck;

    /**
     * cu1标签
     */
    private String cu1;

    /**
     * cu2标签
     */
    private String cu2;

    /**
     * cu3标签
     */
    private String cu3;

    /**
     * cu4标签
     */
    private String cu4;

    /**
     * cu5标签
     */
    private String cu5;

    /**
     * cu6标签
     */
    private String cu6;

    /**
     * cu7标签
     */
    private String cu7;
}