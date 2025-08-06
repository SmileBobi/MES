package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * 物料工序报工表
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
@Data
@TableName("t_report_lock")
public class ReportLockDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 物料产品编码 / 产品序列号
     */
    private String materialProductionCode;
}
