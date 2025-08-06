package cn.com.pinai.center.bean.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/1/28 14:39
 */
@TableName(value = "t_non_scan_report", autoResultMap = true)
@Data
public class NonScanReportDo {

    @TableId(type = IdType.AUTO)
    private String id;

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
