package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.bean.api.entity.CCDImageDataEntity;
import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "CCD报工返参")
public class CCDReportOutInfo extends CommonOutput {

    @ApiModelProperty(value = "物料工序报工ID")
    @ExcelProperty(value = "单据编码", index = 0)
    private String reportId;

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    @ExcelProperty(value = "序列号", index = 2)
    private String materialProductionCode;

    @ApiModelProperty(value = "物料编码 / 料号")
    @ExcelProperty(value = "料号", index = 3)
    private String materialCode;

    @ApiModelProperty(value = "订单ID")
    @ExcelProperty(value = "订单编码", index = 1)
    private String orderId;

    @ApiModelProperty(value = "设备ID")
    @ExcelIgnore
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    @ExcelProperty(value = "设备", index = 5)
    private String equipmentName;

    @ApiModelProperty(value = "产线编码")
    @ExcelIgnore
    private String productionLineId;

    @ApiModelProperty(value = "产线名称")
    @ExcelProperty(value = "产线", index = 4)
    private String productionLineName;

    @ApiModelProperty(value = "工序编码")
    @ExcelIgnore
    private String procedureCode;

    @ApiModelProperty(value = "操作人")
    @ExcelIgnore
    private String operationUser;

    @ApiModelProperty(value = "操作人名称")
    @ExcelProperty(value = "负责人", index = 10)
    private String operationUsername;

    @ApiModelProperty(value = "操作时间")
    @ExcelProperty(value = "报工时间", index = 9)
    private Date operationTime;

    @ApiModelProperty(value = "操作类型")
    @ExcelIgnore
    private String operationType;

    @ApiModelProperty(value = "操作类型描述")
    @ExcelProperty(value = "操作类型", index = 11)
    private String operationTypeDesc;

    @ApiModelProperty(value = "报工类型")
    @ExcelIgnore
    private String reportType;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    @ExcelIgnore
    private Integer result;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    @ExcelIgnore
    private Integer reportLock;

    @ApiModelProperty(value = "报工结果描述")
    @ExcelProperty(value = "结果", index = 6)
    private String resultDesc;

    @ApiModelProperty(value = "解绑标识")
    @ExcelIgnore
    private Boolean unbindSign;

    @ApiModelProperty(value = "解绑状态")
    @ExcelProperty(value = "解绑状态",index = 7)
    private String unbindSignDesc;

    @ApiModelProperty(value = "报工结果描述")
    @ExcelProperty(value = "锁定状态", index = 8)
    private String reportLockDesc;

    @ApiModelProperty(value = "额外信息")
    @ExcelIgnore
    private List<CCDImageDataEntity> imgList;

    @ApiModelProperty(value = "异常编码")
    @ExcelProperty(value = "异常编码", index = 12)
    private String errorCode;

    @ApiModelProperty(value = "异常原因")
    @ExcelProperty(value = "异常原因", index = 13)
    private String errorReason;

    @ApiModelProperty(value = "创建时间")
    @ExcelIgnore
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelIgnore
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    @ExcelIgnore
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

}
