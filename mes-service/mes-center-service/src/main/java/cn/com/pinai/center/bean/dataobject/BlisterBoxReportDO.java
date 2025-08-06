package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * 吸塑盒报工表
 * </p>
 *
 * @author pinai
 * @since 2023-06-20 08:47:25
 */
@Data
@TableName("t_blister_box_report")
public class BlisterBoxReportDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 单据编号
     */
    private String reportId;

    /**
     * 原材料批次
     */
    private String rawMaterialBatch;

    /**
     * 产线ID
     */
    private String productionLineId;

    /**
     * 产线名称
     */
    private String productionLineName;

    /**
     * 设备ID
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 电阻值上限
     */
    private Double resistanceUpperLimit;

    /**
     * 电阻值下限
     */
    private Double resistanceLowerLimit;

    /**
     * 电阻值
     */
    private Double resistance;

    /**
     * 报工结果【1-OK;0-NG】
     */
    private Integer result;

    /**
     * 操作人
     */
    private String operationUser;

    /**
     * 操作时间
     */
    private Date operationTime;


}
