package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 *
 * </p>
 *
 * @author linpl
 * @since 2022-01-15 10:50:23
 */
@Data
@TableName("t_weld_report")
public class WeldReportDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 物料工序报工ID
     */
    private String reportId;

    /**
     * 物料产品编码 / 产品序列号
     */
    private String materialProductionCode;

    /**
     * 工序编码
     */
    private String procedureCode;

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
     * 设备编号
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 报工结果
     */
    private Integer result;

    /**
     * 报工类型
     */
    private String reportType;

    /**
     * 操作人
     */
    private String operationUser;

    /**
     * 操作时间
     */
    private String operationTime;

}
