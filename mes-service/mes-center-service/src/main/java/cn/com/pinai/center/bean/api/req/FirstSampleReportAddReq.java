package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.api.entity.FirstSampleCheckDataEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "首样报告新增入参")
public class FirstSampleReportAddReq extends CommonRequest {

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;

    @ApiModelProperty(value = "工序名称")
    private String workProcedureName;

    @ApiModelProperty(value = "模穴数")
    private String modHoleNum;

    @ApiModelProperty(value = "机台号")
    private String machineCode;

    @ApiModelProperty(value = "样品数")
    private Integer sampleNum;

    @ApiModelProperty(value = "材料")
    private String material;

    @ApiModelProperty(value = "校验员")
    private String verifier;

    @ApiModelProperty(value = "校验数据")
    private List<FirstSampleCheckDataEntity> CheckDataEntities;

    @ApiModelProperty(value = "最终判定结果【1-OK;0-NG】")
    private Integer finalResult;

    @ApiModelProperty(value = "图片地址")
    private String fileAddress;

}