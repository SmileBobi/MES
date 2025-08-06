package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 检验项
 * </p>
 *
 * @author pinai
 * @since 2024-05-17 08:53:54
 */
@Data
@TableName("t_inspect_item")
public class InspectItemDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 检验项编码
     */
    private String inspectCode;

    /**
     * 检验项名称
     */
    private String inspectName;


}
