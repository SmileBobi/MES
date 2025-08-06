package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 检验规格
 * </p>
 *
 * @author pinai
 * @since 2024-05-21 15:34:44
 */
@Data
@TableName("t_inspect_norms")
public class InspectNormsDO extends BaseDO {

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

    /**
     * 方法/仪器
     */
    private String method;

    /**
     * 检验规格
     */
    private String norms;

    /**
     * 所属料号
     */
    private String materialCode;

}
