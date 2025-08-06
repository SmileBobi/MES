package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * 物料工序报工表
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
@Data
@TableName("t_material_produce_report")
public class MaterialProduceReportDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 物料工序报工ID
     */
    private String reportId;

    /**
     * 物料产品编码 / 产品序列号
     */
    private String materialProductionCode;

    /**
     * 物料产品副编码 / 产品副序列号
     */
    private String materialProductionCodeAuxiliary;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 订单ID
     */
    private String orderId;

    private String machineTypeId;

    /**
     * 设备ID
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 产品ID
     */
    private String productionLineId;

    /**
     * 产线名称
     */
    private String productionLineName;

    /**
     * 工序编码
     */
    private String procedureCode;

    /**
     * 操作人
     */
    private String operationUser;

    /**
     * 操作时间
     */
    private Date operationTime;

    /**
     * 操作类型【1-初判;2-复判】
     */
    private String operationType;

    /**
     * 报工类型
     */
    private String reportType;

    /**
     * 锁定状态【1-锁定;0-未锁定】
     */
    private Integer reportLock;

    /**
     * 包装箱号
     */
    private String  packageCode;

    /**
     * 报工结果【1-OK;0-NG】
     */
    private Integer result;

    /**
     * 额外信息
     */
    private String extraInfo;

    /**
     * 异常编号
     */
    private String errorCode;

    /**
     * 新纪录标识 1 新纪录，0 旧记录
     */
    private Boolean newRecord;

    /**
     * 原材料批次号
     */
    private String tcoLot;
    /**
     * 产品日期
     */
    private Date productionDate;

    /**
     * 解绑标识，1 解绑 0 正常
     */
    private Boolean unbindSign;

    /**
     * 重绘标识，1 重绘 0 正常
     */
    private Boolean repaintSign;
}
