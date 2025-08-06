package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 自定义开关状态说明表
 */
@TableName(value = "t_custom_switch", autoResultMap = true)
@Data
public class CustomSwitchDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 自定义类型
     */
    private String category;

    /**
     * 自定义状态
     */
    private String status;

    /**
     * 自定义说明
     */
    private String description;

}
