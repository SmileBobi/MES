package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import java.util.Date;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 
* </p>
*
* @author 
* @since 2022-01-04 10:46:59
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class PrWorkProcedureEntity extends ObjectEntity {

    private Long id;

    /**
     * 工序code
     */
    private String workProcedureCode;

    /**
     * 工序名称
     */
    private String workProcedureName;

    /**
     * 工艺路线编号
     */
    private String processCode;

    /**
     * 序号
     */
    private Integer serialNum;

    /**
     * 报工：true：需报工 false：不需报工
     */
    private Boolean workReport;

    private String workReportNonScan;

}