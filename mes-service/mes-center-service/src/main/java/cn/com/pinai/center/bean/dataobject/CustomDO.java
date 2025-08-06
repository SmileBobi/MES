package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@TableName(value = "t_custom", autoResultMap = true)
@Data
public class CustomDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String customId;

    /**
     * 单据编号
     */
    private String code;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;

    /**
     * 审核用户
     */
    private String checkUser;
    /**
     * 审核时间
     */
    private Date checkTime;
}
