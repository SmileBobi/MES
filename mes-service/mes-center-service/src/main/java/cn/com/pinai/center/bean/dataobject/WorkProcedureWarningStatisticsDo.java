package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 *
 *
 * @author junhe
 * @since 2021-12-30 14:56:04
 */
@TableName("t_warning_statistics")
@EqualsAndHashCode(callSuper = true)
@Data
public class WorkProcedureWarningStatisticsDo extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 工序编码
     */
    private String code;

    /**
     * 工序名称
     */
    private String name;

    /**
     * 机种编码
     */
    private String machineCode;

    /**
     * 机种名称
     */
    private String machineName;

    /**
     * 良率预警值下限
     */
    private Double lowLimit;

    /**
     * 良率值
     */
    private Double warningValue;

    /**
     * 良品数
     */
    private Integer okNumber;

    /**
     * 不良数
     */
    private Integer ngNumber;

    /**
     * 是否预警
     */
    private Integer isWarning;

    /**
     * 取值时间段
     */
    private String valuePeriod;


}
