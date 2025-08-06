package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 设备停机状态表
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_shutdown_clean_material_equipment", autoResultMap = true)
public class ShutdownCleanMaterialEquipmentDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 设备id
     */
    private String equipmentId;
    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 停机开始时间
     */
    private Date startTime;

    /**
     * 停机结束时间
     */
    private Date endTime;

    /**
     * 停机状态（1：是，0：否）
     */
    private String status;

}
