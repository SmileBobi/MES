package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Data
@TableName("t_gauge")
public class GaugeDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 治具名称
     */
    private String gaugeName;

    /**
     * 序列号上限个数
     */
    private Integer serialNumberUpperLimit;

    /**
     * 冶具良率下限
     */
    private Integer yieldFloor;

    /**
     * 治具状态：1 正常 2 保养中 3 已达上限
     */
    private Integer gaugeStatus;

    /**
     * 保养周期
     */
    private Long maintainCycle;

    /**
     * 上次保养次数
     */
    private Long lastMaintainCount;

    /**
     * 预估下次保养次数
     */
    private Long estimateMaintainCount;

    /**
     * 距离下次保养还剩次数
     */
    private Long surplusUseCount;

    /**
     * 单据状态:已审核、未审核
     */
    private Integer status;

    /**
     * 使用次数
     */
    private Long useCount;

    /**
     * 备注
     */
    private String remark;

    /**
     * 治/模具类别：1 治具、2 模具
     */
    private String category;

    /**
     * 治具类别
     */
    private String gaugeType;

    /**
     * 寿命上限
     */
    private Long lifeUpperLimit;

    /**
     * 制作日期
     */
    private Date creationDate;

    /**
     * 所属工序编码
     */
    private String procedureCode;

    /**
     * 所属工序
     */
    private String procedureName;

    /**
     * 机种编码
     */
    private String machineCode;

    /**
     * 机种名称
     */
    private String machineName;

    /**
     * 穴数
     */
    private Integer cavity;

    /**
     * 保养预警阈值
     */
    private Integer maintenanceWarningThreshold;

    /**
     * 图纸流水号
     */
    private String sheetCode;

    /**
     * 治具图纸名称
     */
    private String gaugeSheetName;

    /**
     * 治具图纸上传地址
     */
    private String gaugeSheetAddress;

    /**
     * 量测数据名称
     */
    private String measurementDataName;

    /**
     * 量测数据上传地址
     */
    private String measurementDataAddress;

    /**
     * 开始维修时间
     */
    private Date maintenanceStartTime;

    /**
     * 验收时间
     */
    private Date acceptTime;

    /**
     * 验收人
     */
    private String acceptName;

}
