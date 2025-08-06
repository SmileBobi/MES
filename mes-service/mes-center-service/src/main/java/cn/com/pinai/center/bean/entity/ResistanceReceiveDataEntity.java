package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.bean.api.entity.ResistanceDataEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@ApiModel("传输电阻数据请求")
public class ResistanceReceiveDataEntity extends CommonRequest {

    @NotBlank(message = "设备编号不能为空")
    private String equipment;

    @NotBlank(message = "序列号不能为空")
    private String sequence;

    private String sequenceAuxiliary;

    @NotBlank(message = "电阻结果不能为空")
    private String result;

    private Double resistance1;

    private Double upperLimit1;

    private Double lowerLimit1;

    private Double difference1;

    private Double resistance2;

    private Double upperLimit2;

    private Double lowerLimit2;

    private Double difference2;

    private Double resistance3;

    private Double upperLimit3;

    private Double lowerLimit3;

    private Double difference3;

    private Double resistance4;

    private Double upperLimit4;

    private Double lowerLimit4;

    private Double difference4;

    private Double resistance5;

    private Double upperLimit5;

    private Double lowerLimit5;

    private Double difference5;

    private Double resistance6;

    private Double upperLimit6;

    private Double lowerLimit6;

    private Double difference6;

    private Double resistance7;

    private Double upperLimit7;

    private Double lowerLimit7;

    private Double difference7;

    private Double resistance8;

    private Double upperLimit8;

    private Double lowerLimit8;

    private Double difference8;

    private Double resistance9;

    private Double upperLimit9;

    private Double lowerLimit9;

    private Double difference9;

    private Date operationTime;

    private String operationUser;

    private List<ResistanceDataEntity> resistanceList;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;


    public List<ResistanceDataEntity> getResistanceListData(){
        List<ResistanceDataEntity> resistanceList = new ArrayList<>();
        if(!ObjectUtil.isNull(this.resistance1)){
            ResistanceDataEntity resistance = new ResistanceDataEntity();
            resistance.setResistance(this.resistance1);
            resistance.setLowerLimit(this.lowerLimit1);
            resistance.setUpperLimit(this.upperLimit1);
            resistance.setDifference(this.difference1);
            resistanceList.add(resistance);
        }
        if(!ObjectUtil.isNull(this.resistance2)){
            ResistanceDataEntity resistance = new ResistanceDataEntity();
            resistance.setResistance(this.resistance2);
            resistance.setLowerLimit(this.lowerLimit2);
            resistance.setUpperLimit(this.upperLimit2);
            resistance.setDifference(this.difference2);
            resistanceList.add(resistance);
        }
        if(!ObjectUtil.isNull(this.resistance3)){
            ResistanceDataEntity resistance = new ResistanceDataEntity();
            resistance.setResistance(this.resistance3);
            resistance.setLowerLimit(this.lowerLimit3);
            resistance.setUpperLimit(this.upperLimit3);
            resistance.setDifference(this.difference3);
            resistanceList.add(resistance);
        }
        if(!ObjectUtil.isNull(this.resistance4)){
            ResistanceDataEntity resistance = new ResistanceDataEntity();
            resistance.setResistance(this.resistance4);
            resistance.setLowerLimit(this.lowerLimit4);
            resistance.setUpperLimit(this.upperLimit4);
            resistance.setDifference(this.difference4);
            resistanceList.add(resistance);
        }
        if(!ObjectUtil.isNull(this.resistance5)){
            ResistanceDataEntity resistance = new ResistanceDataEntity();
            resistance.setResistance(this.resistance5);
            resistance.setLowerLimit(this.lowerLimit5);
            resistance.setUpperLimit(this.upperLimit5);
            resistance.setDifference(this.difference5);
            resistanceList.add(resistance);
        }
        if(!ObjectUtil.isNull(this.resistance6)){
            ResistanceDataEntity resistance = new ResistanceDataEntity();
            resistance.setResistance(this.resistance6);
            resistance.setLowerLimit(this.lowerLimit6);
            resistance.setUpperLimit(this.upperLimit6);
            resistance.setDifference(this.difference6);
            resistanceList.add(resistance);
        }
        if(!ObjectUtil.isNull(this.resistance7)){
            ResistanceDataEntity resistance = new ResistanceDataEntity();
            resistance.setResistance(this.resistance7);
            resistance.setLowerLimit(this.lowerLimit7);
            resistance.setUpperLimit(this.upperLimit7);
            resistance.setDifference(this.difference7);
            resistanceList.add(resistance);
        }
        if(!ObjectUtil.isNull(this.resistance8)){
            ResistanceDataEntity resistance = new ResistanceDataEntity();
            resistance.setResistance(this.resistance8);
            resistance.setLowerLimit(this.lowerLimit8);
            resistance.setUpperLimit(this.upperLimit8);
            resistance.setDifference(this.difference8);
            resistanceList.add(resistance);
        }
        if(!ObjectUtil.isNull(this.resistance9)){
            ResistanceDataEntity resistance = new ResistanceDataEntity();
            resistance.setResistance(this.resistance9);
            resistance.setLowerLimit(this.lowerLimit9);
            resistance.setUpperLimit(this.upperLimit9);
            resistance.setDifference(this.difference9);
            resistanceList.add(resistance);
        }
        return resistanceList;
    }
}
