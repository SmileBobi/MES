package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 序列号编码规则表
 * </p>
 *
 * @author pinai
 * @since 2024-04-16 15:51:27
 */
@Data
@TableName("t_verify_rule")
public class VerifyRuleDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 料号
     */
    private String type;

    /**
     * 标记
     */
    private String flag;

    /**
     * 索引
     */
    private Integer subscript;


}
