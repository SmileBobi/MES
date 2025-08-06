package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;

/**
 * <p>
 * 目标产量表
 * </p>
 *
 * @author linpl
 * @since 2022-03-10 10:08:01
 */
@Data
@TableName("t_target_yield")
public class TargetYieldDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 单据编码
     */
    private String yieldId;

    /**
     * 考勤日期
     */
    private LocalDate attendanceDate;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;

    /**
     * 机种id
     */
    private String machineTypeId;

    /**
     * 机种名称
     */
    private String machineTypeName;

    /**
     * A-白班，B-夜班
     */
    private String shift;

    /**
     * 目标产量
     */
    private Integer targetYield;

    /**
     * 审核用户
     */
    private String checkUser;

    /**
     * 审核时间
     */
    private Date checkTime;


}
