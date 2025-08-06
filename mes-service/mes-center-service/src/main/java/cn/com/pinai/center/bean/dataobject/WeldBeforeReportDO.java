package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 3514线焊接前报工明细表
 * </p>
 *
 * @author pinai
 * @since 2024-04-17 14:28:59
 */
@Data
@TableName("t_weld_before_report")
public class WeldBeforeReportDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 物料产品编码 / 产品序列号
     */
    private String materialProductionCode;

    /**
     * 订单编号
     */
    private String orderId;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 治具名称
     */
    private String gaugeName;

    /**
     * 点位信息
     */
    private Integer pointInfo;

    /**
     * 设备编号
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 原材料批次号
     */
    private String tcoLot;

    /**
     * 摆放位置
     */
    private String position;

    /**
     * 总点位数
     */
    private Integer pointsNum;

    /**
     * 操作人
     */
    private String operationUser;

    /**
     * 操作时间
     */
    private LocalDateTime operationTime;


}
