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
@TableName("t_gauge_maintenance_items")
public class GaugeMaintenanceItemsDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 维修项内容
     */
    private String content;

}
