package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 停机清料
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_shutdown_clean_material", autoResultMap = true)
public class ShutdownCleanMaterialDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 产线id
     */
    private String productionLineId;
    /**
     * 产线名称
     */
    private String productionLineName;

    /**
     * 设备id
     */
    private String equipmentId;
    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 成品料号
     */
    private String finishedProductMaterialCode;

    /**
     * TCO料号
     */
    private String shipmentItemNo;

    /**
     * 停机时长
     */
    private Integer shutdownDuration;

    /**
     * 停机开始时间
     */
    private Date startTime;

    /**
     * 停机结束时间
     */
    private Date endTime;

    private Date createTime;

}
