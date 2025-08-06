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
 * @author junhe
 * @since 2022-03-04 11:35:07
 */
@Data
@TableName("t_gauge_upkeep_items")
public class GaugeUpkeepItemsDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 保养项内容
     */
    private String content;

    /**
     * SOP文件地址
     */
    private String fileAddress;

}
