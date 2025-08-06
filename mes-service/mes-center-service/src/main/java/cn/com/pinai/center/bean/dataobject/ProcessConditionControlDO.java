package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

/**
 * <p>
 * 制程条件管制
 * </p>
 *
 * @author pinai
 * @since 2024-06-11 17:16:26
 */
@Data
@TableName("t_process_condition_control")
public class ProcessConditionControlDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 工序code
     */
    private String workProcedureCode;

    /**
     * 工序名称（管制内容）
     */
    private String workProcedureName;

    /**
     * 规格值（mm）
     */
    private BigDecimal specificationValue;

    /**
     * 公差（mm）
     */
    private BigDecimal tolerance;

    /**
     * 规格说明
     */
    private String description;


}
