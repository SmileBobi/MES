package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.util.Date;

import lombok.Data;

/**
 * <p>
 * 生产异常原因表
 * </p>
 *
 * @author linpl
 * @since 2022-04-21 14:53:46
 */
@Data
@TableName("t_production_error")
public class ProductionErrorDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 单据编码
     */
    private String errorCode;

    /**
     * 异常原因
     */
    private String errorReason;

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
