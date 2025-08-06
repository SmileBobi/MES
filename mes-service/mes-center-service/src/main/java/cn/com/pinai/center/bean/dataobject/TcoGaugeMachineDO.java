package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @description TCO治具与机种关联表
 * @date 2024/11/18
 * @author ljz
 */
@TableName(value = "t_tco_gauge_machine", autoResultMap = true)
@Data
public class TcoGaugeMachineDO extends BaseDO {
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 治具编码 */
    private String gaugeCode;

    /** 治具名称 */
    private String gaugeName;

    /** 机种名称 */
    private String machineTypeName;

}
