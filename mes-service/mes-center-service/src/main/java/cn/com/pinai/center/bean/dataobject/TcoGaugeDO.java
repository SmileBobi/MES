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
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Data
@TableName("t_tco_gauge")
public class TcoGaugeDO extends BaseDO {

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


}
