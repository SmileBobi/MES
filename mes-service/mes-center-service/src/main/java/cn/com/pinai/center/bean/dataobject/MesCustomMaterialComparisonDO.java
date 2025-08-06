package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value = "t_custom_material", autoResultMap = true)
public class MesCustomMaterialComparisonDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String serialNumber;

    private String customId;

    private String factoryMaterialNumber;

    private String customMaterialNumber;

    private String specification;

    private String printNumber;

}
