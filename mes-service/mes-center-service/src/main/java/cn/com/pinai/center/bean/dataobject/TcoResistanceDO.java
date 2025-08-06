package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @description TCO电测阻值规则表
 * @date 2024/11/04
 * @author ljz
 */
@TableName(value = "t_tco_resistance", autoResultMap = true)
@Data
public class TcoResistanceDO extends BaseDO {
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 机种id */
    private String machineTypeId;

    /** 机种名称 */
    private String machineTypeName;

    /** 电阻上限 */
    private Double resistanceUpperLimit;

    /** 电阻下限 */
    private Double resistanceLowerLimit;

    /** 单据状态:已审核、未审核 */
    private Integer status;

}
