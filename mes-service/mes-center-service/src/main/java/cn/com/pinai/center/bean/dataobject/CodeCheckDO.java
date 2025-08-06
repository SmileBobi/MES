package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 喷码校验表
 * </p>
 *
 * @author pinai
 * @since 2025-04-19 08:26:19
 */
@Data
@TableName("t_code_check")
public class CodeCheckDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 喷码开头校验内容
     */
    private String checkContent;


}
