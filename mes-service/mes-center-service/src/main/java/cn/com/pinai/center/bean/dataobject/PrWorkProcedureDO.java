package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 
 * </p>
 *
 * @author 
 * @since 2022-01-04 10:46:59
 */
@Data
@TableName("t_pr_work_procedure")
public class PrWorkProcedureDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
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

    /**
     * 非扫码报工 0/1 不需要/需要
     */
    private String workReportNonScan;
}
