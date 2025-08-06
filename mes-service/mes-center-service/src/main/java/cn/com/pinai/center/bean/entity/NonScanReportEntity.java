package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

import java.util.Date;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/1/28 14:26
 */
@Data
public class NonScanReportEntity extends ObjectEntity {

    private String reportId;
    private String orderId;
    private String materialProductionCode;
    private String workProcedureId;
    private String workProcedureCode;
    private String workProcedureName;
    private String okNum;
    private String ngNum;
    private Date reportTime;
    private String reportUser;
    private String gaugeCode1;
    private String gaugeCode2;
    private String gaugeCode3;
    private String gaugeCode4;
    private String gaugeCode5;
    private String gaugeCode6;
    private String gaugeCode7;
    private String gaugeCode8;
    private String gaugeCode9;
    private String gaugeCode10;
    private String gaugeCode11;
    private String gaugeCode12;

}
