package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * cu标签
 * </p>
 *
 * @author sw
 * @since 2024-07-18 14:16:38
 */
@Data
@TableName("t_pre_process_order_relation")
public class PreProcessOrderRelationDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 前制程订单ID
     */
    private String preProcessOrderId;

    /**
     * cu1标签
     */
    private String cu1;

    /**
     * cu2标签
     */
    private String cu2;

    /**
     * cu3标签
     */
    private String cu3;

    /**
     * cu4标签
     */
    private String cu4;

    /**
     * cu5标签
     */
    private String cu5;

    /**
     * cu6标签
     */
    private String cu6;

    /**
     * cu7标签
     */
    private String cu7;


}
