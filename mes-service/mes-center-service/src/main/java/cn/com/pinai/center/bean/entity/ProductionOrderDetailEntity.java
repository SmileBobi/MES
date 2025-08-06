package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Date;

/**
 * <p>
 * 订单产品明细表
 * </p>
 *
 * @author linpl
 * @since 2022-01-17 13:54:43
 */
@Data
public class ProductionOrderDetailEntity implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 工序编码
     */
    private String procedureCode;

    /**
     * 工序名称
     */
    private String procedureName;

    /**
     * 计划数量
     */
    private Integer plannedQuantity;

    /**
     * 完成的数量
     */
    @RelationField(relationFor = RelationHandlerIdentifier.ORDER_INFO,
            field = "accomplishQuantity",
            relationCondition = @RelationCondition(selfField = "orderId",
                    batchRelationField = "orderIds",
                    resultRelationField = "orderId"))
    private Integer accomplishQuantity;

    private Integer ngQuantity;

    private Integer okQuantity;

    private String passRate;

    private Boolean workReport;

    private String workReportNonScan;

    @RelationField(relationFor = RelationHandlerIdentifier.ORDER_INFO,
            field = "parentOrderId",
            relationCondition = @RelationCondition(selfField = "orderId",
                    batchRelationField = "orderIds",
                    resultRelationField = "orderId"))
    private String parentOrderId;

    @RelationField(relationFor = RelationHandlerIdentifier.ORDER_INFO,
            field = "certificateTime",
            relationCondition = @RelationCondition(selfField = "orderId",
                    batchRelationField = "orderIds",
                    resultRelationField = "orderId"))
    private Date certificateTime;

    @RelationField(relationFor = RelationHandlerIdentifier.ORDER_INFO,
            field = "closeStatus",
            relationCondition = @RelationCondition(selfField = "orderId",
                    batchRelationField = "orderIds",
                    resultRelationField = "orderId"))
    private String closeStatus;

    @RelationField(relationFor = RelationHandlerIdentifier.ORDER_INFO,
            field = "materialName",
            relationCondition = @RelationCondition(selfField = "orderId",
                    batchRelationField = "orderIds",
                    resultRelationField = "orderId"))
    private String materialName;

    @RelationField(relationFor = RelationHandlerIdentifier.ORDER_INFO,
            field = "workCenterName",
            relationCondition = @RelationCondition(selfField = "orderId",
                    batchRelationField = "orderIds",
                    resultRelationField = "orderId"))
    private String workCenterName;

    @RelationField(relationFor = RelationHandlerIdentifier.ORDER_INFO,
            field = "unit",
            relationCondition = @RelationCondition(selfField = "orderId",
                    batchRelationField = "orderIds",
                    resultRelationField = "orderId"))
    private String unit;

    public String getPercent() {
        double result = ngQuantity.doubleValue() + okQuantity.doubleValue();
        return this.percent(okQuantity.doubleValue(), result);
    }

    public String percent(double d, double e) {
        if (e == 0) {
            return "0%";
        }
        double p = d / e;
        DecimalFormat nf = (DecimalFormat) NumberFormat.getPercentInstance();
        //00表示小数点2位
        nf.applyPattern("00%");
        //2表示精确到小数点后2位
        nf.setMaximumFractionDigits(2);
        return nf.format(p);
    }

}