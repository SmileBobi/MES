package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.io.Serializable;

/**
 * (TWorkProcedure)实体类
 *
 * @author makejava
 * @since 2021-12-30 14:56:04
 */
@TableName("t_work_procedure")
@EqualsAndHashCode(callSuper = true)
@Data
public class WorkProcedureDo extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 单据编号
     */
    private String code;
    /**
     * 工序名称
     */
    private String name;

    /**
     * 预警工序：1. 是   2. 否
     */
    private Integer warningProcedure;

    /**
     * 良率下限
     */
    private Double lowLimit;

    /**
     * 是否计算复判:1. 是   2. 否
     */
    private Integer calculateReJudgment;
    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;

    /**
     * 审核用户
     */
    private String checkUser;
    /**
     * 审核时间
     */
    private Date checkTime;
}
