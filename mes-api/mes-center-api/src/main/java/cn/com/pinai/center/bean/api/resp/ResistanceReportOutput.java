package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.bean.api.entity.ResistanceDataEntity;
import cn.com.pinai.core.constant.CommonOutput;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "电阻报工查询出参")
public class ResistanceReportOutput extends CommonOutput {

    @ApiModelProperty(value = "物料工序报工ID")
    @ExcelProperty(value = "单据编码", index = 0)
    private String reportId;


    @ApiModelProperty(value = "订单ID")
    @ExcelProperty(value = "订单编码", index = 1)
    private String orderId;

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    @ExcelProperty(value = "序列号", index = 2)
    private String materialProductionCode;

    @ApiModelProperty(value = "物料产品副编码 / 产品副序列号")
    @ExcelProperty(value = "副序列号", index = 3)
    private String materialProductionCodeAuxiliary;

    @ApiModelProperty(value = "物料编码 / 料号")
    @ExcelProperty(value = "料号", index = 4)
    private String materialCode;

    @ApiModelProperty(value = "设备ID")
    @ExcelIgnore
    private String equipmentId;

    @ApiModelProperty(value = "产线名称")
    @ExcelProperty(value = "产线", index = 5)
    private String productionLineName;

    @ApiModelProperty(value = "设备名称")
    @ExcelProperty(value = "设备", index = 6)
    private String equipmentName;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    @ExcelIgnore
    private Integer result;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    @ExcelProperty(value = "结果", index = 7)
    private String resultDesc;

    @ApiModelProperty(value = "解绑标识")
    @ExcelIgnore
    private Boolean unbindSign;

    @ApiModelProperty(value = "解绑状态")
    @ExcelProperty(value = "解绑状态",index = 8)
    private String unbindSignDesc;

    @ApiModelProperty(value = "报工人员用户Id")
    @ExcelIgnore
    private String operationUser;

    @ApiModelProperty(value = "报工人员")
    @ExcelProperty(value = "报工人员", index = 9)
    private String operationUsername;

    @ApiModelProperty(value = "操作时间")
    @ExcelProperty(value = "报工时间", index = 10)
    private Date operationTime;
    /**
     * 电阻值
     */
    @ApiModelProperty(value = "电阻一阻值")
    @ExcelProperty(value = "电阻一阻值", index = 11)
    private Double resistance1;
    /**
     * 电阻上限
     */
    @ApiModelProperty(value = "电阻一上限")
    @ExcelProperty(value = "电阻一上限", index = 12)
    private Double upperLimit1;
    /**
     * 电阻下限
     */
    @ApiModelProperty(value = "电阻一下限")
    @ExcelProperty(value = "电阻一下限", index = 13)
    private Double lowerLimit1;
    /**
     * 电阻一差值
     */
    @ApiModelProperty(value = "电阻一差值")
    @ExcelProperty(value = "电阻一差值", index = 14)
    private Double difference1;
    /**
     * 电阻值
     */
    @ApiModelProperty(value = "电阻二阻值")
    @ExcelProperty(value = "电阻二阻值", index = 15)
    private Double resistance2;
    /**
     * 电阻上限
     */
    @ApiModelProperty(value = "电阻二上限")
    @ExcelProperty(value = "电阻二上限", index = 16)
    private Double upperLimit2;
    /**
     * 电阻下限
     */
    @ApiModelProperty(value = "电阻二下限")
    @ExcelProperty(value = "电阻二下限", index = 17)
    private Double lowerLimit2;
    /**
     * 电阻一差值
     */
    @ApiModelProperty(value = "电阻二差值")
    @ExcelProperty(value = "电阻二差值", index = 18)
    private Double difference2;
    /**
     * 电阻值
     */
    @ApiModelProperty(value = "电阻三阻值")
    @ExcelProperty(value = "电阻三阻值", index = 19)
    private Double resistance3;
    /**
     * 电阻上限
     */
    @ApiModelProperty(value = "电阻三上限")
    @ExcelProperty(value = "电阻三上限", index = 20)
    private Double upperLimit3;
    /**
     * 电阻下限
     */
    @ApiModelProperty(value = "电阻三下限")
    @ExcelProperty(value = "电阻三下限", index = 21)
    private Double lowerLimit3;
    /**
     * 电阻一差值
     */
    @ApiModelProperty(value = "电阻三差值")
    @ExcelProperty(value = "电阻三差值", index = 22)
    private Double difference3;
    /**
     * 电阻值
     */
    @ApiModelProperty(value = "电阻四阻值")
    @ExcelProperty(value = "电阻四阻值", index = 23)
    private Double resistance4;
    /**
     * 电阻上限
     */
    @ApiModelProperty(value = "电阻四上限")
    @ExcelProperty(value = "电阻四上限", index = 24)
    private Double upperLimit4;
    /**
     * 电阻下限
     */
    @ApiModelProperty(value = "电阻四下限")
    @ExcelProperty(value = "电阻四下限", index = 25)
    private Double lowerLimit4;
    /**
     * 电阻一差值
     */
    @ApiModelProperty(value = "电阻四差值")
    @ExcelProperty(value = "电阻四差值", index = 26)
    private Double difference4;
    /**
     * 电阻值
     */
    @ApiModelProperty(value = "电阻五阻值")
    @ExcelProperty(value = "电阻五阻值", index = 27)
    private Double resistance5;
    /**
     * 电阻上限
     */
    @ApiModelProperty(value = "电阻五上限")
    @ExcelProperty(value = "电阻五上限", index = 28)
    private Double upperLimit5;
    /**
     * 电阻下限
     */
    @ApiModelProperty(value = "电阻五下限")
    @ExcelProperty(value = "电阻五下限", index = 29)
    private Double lowerLimit5;
    /**
     * 电阻一差值
     */
    @ApiModelProperty(value = "电阻五差值")
    @ExcelProperty(value = "电阻五差值", index = 30)
    private Double difference5;
    /**
     * 电阻值
     */
    @ApiModelProperty(value = "电阻六阻值")
    @ExcelProperty(value = "电阻六阻值", index = 31)
    private Double resistance6;
    /**
     * 电阻上限
     */
    @ApiModelProperty(value = "电阻六上限")
    @ExcelProperty(value = "电阻六上限", index = 32)
    private Double upperLimit6;
    /**
     * 电阻下限
     */
    @ApiModelProperty(value = "电阻六下限")
    @ExcelProperty(value = "电阻六下限", index = 33)
    private Double lowerLimit6;
    /**
     * 电阻一差值
     */
    @ApiModelProperty(value = "电阻六差值")
    @ExcelProperty(value = "电阻六差值", index = 34)
    private Double difference6;

    /**
     * 电阻值
     */
    @ApiModelProperty(value = "电阻七阻值")
    @ExcelProperty(value = "电阻七阻值", index = 35)
    private Double resistance7;
    /**
     * 电阻上限
     */
    @ApiModelProperty(value = "电阻七上限")
    @ExcelProperty(value = "电阻七上限", index = 36)
    private Double upperLimit7;
    /**
     * 电阻下限
     */
    @ApiModelProperty(value = "电阻七下限")
    @ExcelProperty(value = "电阻七下限", index = 37)
    private Double lowerLimit7;
    /**
     * 电阻一差值
     */
    @ApiModelProperty(value = "电阻七差值")
    @ExcelProperty(value = "电阻七差值", index = 38)
    private Double difference7;

    /**
     * 电阻值
     */
    @ApiModelProperty(value = "电阻八阻值")
    @ExcelProperty(value = "电阻八阻值", index = 39)
    private Double resistance8;
    /**
     * 电阻上限
     */
    @ApiModelProperty(value = "电阻八上限")
    @ExcelProperty(value = "电阻八上限", index = 40)
    private Double upperLimit8;
    /**
     * 电阻下限
     */
    @ApiModelProperty(value = "电阻八下限")
    @ExcelProperty(value = "电阻八下限", index = 41)
    private Double lowerLimit8;
    /**
     * 电阻一差值
     */
    @ApiModelProperty(value = "电阻八差值")
    @ExcelProperty(value = "电阻八差值", index = 42)
    private Double difference8;
    /**
     * 电阻值
     */
    @ApiModelProperty(value = "电阻九阻值")
    @ExcelProperty(value = "电阻九阻值", index = 43)
    private Double resistance9;
    /**
     * 电阻上限
     */
    @ApiModelProperty(value = "电阻九上限")
    @ExcelProperty(value = "电阻九上限", index = 44)
    private Double upperLimit9;
    /**
     * 电阻下限
     */
    @ApiModelProperty(value = "电阻九下限")
    @ExcelProperty(value = "电阻九下限", index = 45)
    private Double lowerLimit9;
    /**
     * 电阻一差值
     */
    @ApiModelProperty(value = "电阻九差值")
    @ExcelProperty(value = "电阻九差值", index = 46)
    private Double difference9;

    @ApiModelProperty(value = "异常编码")
    @ExcelIgnore
    private String errorCode;

    @ApiModelProperty(value = "异常原因")
    @ExcelIgnore
    private String errorReason;

    /**
     * 添加电阻值
     *
     * @param type
     * @param entity
     * @return
     */
    public void setResistanceData(Integer type, ResistanceDataEntity entity) {
        switch (type) {
            case 0:
                this.resistance1 = entity.getResistance();
                this.upperLimit1 = entity.getUpperLimit();
                this.lowerLimit1 = entity.getLowerLimit();
                if(ObjectUtil.isNotNull(entity.getDifference())){
                    this.difference1 = entity.getDifference();
                }else{
                    this.difference1 = 0.00;
                }
                break;
            case 1:
                this.resistance2 = entity.getResistance();
                this.upperLimit2 = entity.getUpperLimit();
                this.lowerLimit2 = entity.getLowerLimit();
                if(ObjectUtil.isNotNull(entity.getDifference())){
                    this.difference2 = entity.getDifference();
                }else{
                    this.difference2 = 0.00;
                }
                break;
            case 2:
                this.resistance3 = entity.getResistance();
                this.upperLimit3 = entity.getUpperLimit();
                this.lowerLimit3 = entity.getLowerLimit();
                if(ObjectUtil.isNotNull(entity.getDifference())){
                    this.difference3 = entity.getDifference();
                }else{
                    this.difference3 = 0.00;
                }
                break;
            case 3:
                this.resistance4 = entity.getResistance();
                this.upperLimit4 = entity.getUpperLimit();
                this.lowerLimit4 = entity.getLowerLimit();
                if(ObjectUtil.isNotNull(entity.getDifference())){
                    this.difference4 = entity.getDifference();
                }else{
                    this.difference4 = 0.00;
                }
                break;
            case 4:
                this.resistance5 = entity.getResistance();
                this.upperLimit5 = entity.getUpperLimit();
                this.lowerLimit5 = entity.getLowerLimit();
                if(ObjectUtil.isNotNull(entity.getDifference())){
                    this.difference5 = entity.getDifference();
                }else{
                    this.difference5 = 0.00;
                }
                break;
            case 5:
                this.resistance6 = entity.getResistance();
                this.upperLimit6 = entity.getUpperLimit();
                this.lowerLimit6 = entity.getLowerLimit();
                if(ObjectUtil.isNotNull(entity.getDifference())){
                    this.difference6 = entity.getDifference();
                }else{
                    this.difference6 = 0.00;
                }
                break;
            case 6:
                this.resistance7 = entity.getResistance();
                this.upperLimit7 = entity.getUpperLimit();
                this.lowerLimit7 = entity.getLowerLimit();
                if(ObjectUtil.isNotNull(entity.getDifference())){
                    this.difference7 = entity.getDifference();
                }else{
                    this.difference7 = 0.00;
                }
                break;
            case 7:
                this.resistance8 = entity.getResistance();
                this.upperLimit8 = entity.getUpperLimit();
                this.lowerLimit8 = entity.getLowerLimit();
                if(ObjectUtil.isNotNull(entity.getDifference())){
                    this.difference8 = entity.getDifference();
                }else{
                    this.difference8 = 0.00;
                }
                break;
            case 8:
                this.resistance9 = entity.getResistance();
                this.upperLimit9 = entity.getUpperLimit();
                this.lowerLimit9 = entity.getLowerLimit();
                if(ObjectUtil.isNotNull(entity.getDifference())){
                    this.difference9 = entity.getDifference();
                }else{
                    this.difference9 = 0.00;
                }
                break;
            default:
                break;
        }
    }
}