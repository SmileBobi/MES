package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.bean.entity.ProductionOrderDetailEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.constant.CommonOutput;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 订单进度详情
 *
 * @author pinai
 * @date 2021/12/22
 */
@Data
@ApiModel(value = "订单详情进度")
public class ProductionOrderPlanOutInfo extends CommonOutput {

    @ApiModelProperty(value = "订单编号")
    private String orderId;

    @ApiModelProperty(value = "父订单编号")
    private String parentOrderId;

    @ApiModelProperty(value = "凭证日期")
    private Date certificateTime;

    @ApiModelProperty(value = "物料编号")
    private String materialCode;

    @ApiModelProperty(value = "物料名称")
    private String materialName;

    @ApiModelProperty(value = "工作中心")
    private String workCenterName;

    @ApiModelProperty(value = "计划数量")
    private Integer plannedQuantity;

    @ApiModelProperty(value = "单位")
    private String unit;

    @ApiModelProperty(value = "完成数量")
    private Integer accomplishQuantity;

    @ApiModelProperty(value = "工艺路线编码")
    private String processRouteCode;

    @ApiModelProperty(value = "工艺路线名称")
    private String processRouteName;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "结案状态")
    private Integer closeStatus;

    private List<ProductionOrderDetailOutput> plans;
}
