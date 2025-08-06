package cn.com.pinai.center.bean.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 设备良率预警
 * </p>
 *
 * @author linpl
 * @since 2022-02-22 09:51:48
 */
@Data
@TableName("t_equipment_yield_warning")
public class EquipmentYieldWarningDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 预警编码
     */
    private String warningId;

    /**
     * 设备编码
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 良率下限
     */
    private Integer yieldLimit;

    /**
     * 当前良率
     */
    private Integer currentYield;

    private Integer currentOkCount;

    private Integer currentNgCount;

    /**
     * 设备报工类型
     */
    private String reportType;

    /**
     * 预警时间
     */
    private LocalDateTime warningTime;


}
