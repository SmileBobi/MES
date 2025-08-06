package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 制程条件管制
 * </p>
 *
 * @author pinai
 * @since 2024-06-12 10:59:07
 */
@Data
@TableName("t_process_condition_control_records")
public class ProcessConditionControlRecordsDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 工序code
     */
    private String workProcedureCode;

    /**
     * 工序名称（管制内容）
     */
    private String workProcedureName;

    /**
     * 站别
     */
    private String stationType;

    /**
     * 校验员
     */
    private String verifier;

    /**
     * 规格值（mm）
     */
    private BigDecimal specificationValue;

    /**
     * 公差（mm）
     */
    private BigDecimal tolerance;

    /**
     * 实测数值1
     */
    private String testData1;

    /**
     * 实测数值2
     */
    private String testData2;

    /**
     * 规格说明
     */
    private String description;

    /**
     * 判定结果【1-OK;0-NG】
     */
    private Integer result;

    /**
     * 最终判定结果【1-OK;0-NG】
     */
    private Integer finalResult;

    protected Date checkTime;
}
