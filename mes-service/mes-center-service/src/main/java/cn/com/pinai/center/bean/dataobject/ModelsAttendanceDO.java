package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 机种每日出勤表
 * </p>
 *
 * @author linpl
 * @since 2022-03-08 13:57:52
 */
@Data
@TableName("t_models_attendance")
public class ModelsAttendanceDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 考勤编码
     */
    private String attendanceId;

    /**
     * 考勤日期
     */
    private LocalDate attendanceDate;

    /**
     * 机种编码
     */
    private String machineTypeId;

    /**
     * 机种名称
     */
    private String machineTypeName;

    /**
     * 班次【A、B】
     */
    private String shift;

    /**
     * 应到人数
     */
    private Integer supposedNum;

    /**
     * 实到人数
     */
    private Integer actualNum;

    /**
     * 状态【1-已审核；2-未审核】
     */
    private Integer status;

    /**
     * 审核人
     */
    private String auditor;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;


}
