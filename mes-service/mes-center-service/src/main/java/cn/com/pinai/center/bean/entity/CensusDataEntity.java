package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.util.Date;

@Data
public class CensusDataEntity {

    private String equipmentId;

    private Date startTime;

    private Date endTime;

    private String reportType;
}
