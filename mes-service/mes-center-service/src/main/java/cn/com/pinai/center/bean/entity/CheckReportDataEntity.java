package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.util.Date;

/**
 * @author sw
 * @date 2022/3/4 15:08
 */
@Data
public class CheckReportDataEntity{

    private String operationType;

    private String reportType;

    private String equipment;

    private String sequence;

    private Integer result;

    private Date operationTime;

    private String operationUser;

    private Integer reportCount;
}

