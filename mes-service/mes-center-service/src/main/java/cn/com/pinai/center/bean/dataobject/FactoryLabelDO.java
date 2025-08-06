package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "t_factory_label", autoResultMap = true)
public class FactoryLabelDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String customId;

    private String factoryMaterialNumber;

    private String customMaterialNumber;

    private Integer quantity;

    private String packageCode;

    private Date productionDate;

    private String productionLine;

    private String equipmentId;

    private String dc;


}
