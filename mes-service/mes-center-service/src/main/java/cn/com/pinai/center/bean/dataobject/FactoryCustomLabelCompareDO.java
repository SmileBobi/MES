package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * TCO投料
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_factory_custom_label_compare", autoResultMap = true)
public class FactoryCustomLabelCompareDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String batchCode;

    private String customCode;

}
