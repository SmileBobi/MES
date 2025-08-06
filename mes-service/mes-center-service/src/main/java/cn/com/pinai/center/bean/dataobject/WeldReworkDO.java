package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 焊接返工表
 * </p>
 */
@Data
@TableName("t_weld_rework")
public class WeldReworkDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 产品序列号
     */
    private String materialProductionCode;

    /**
     * 替换点位
     */
    private String replaceDot;

    /**
     * 替换DC
     */
    private String replaceDc;

}
