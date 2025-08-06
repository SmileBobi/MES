package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 工作流程简单实体
 *
 * @author pinai
 * @date 2022/01/14
 */
@Data
public class ProcessEntity implements Serializable {

    private String workProcessCode;

    private String workProcessName;

    private Boolean workReport;

    private String workReportNonScan;

    private List<ProcessEquipmentEntity> equipmentList;

}
