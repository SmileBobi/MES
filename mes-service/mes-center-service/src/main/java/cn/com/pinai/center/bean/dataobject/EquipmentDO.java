package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@TableName("t_equipment")
@EqualsAndHashCode(callSuper = true)
public class EquipmentDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String equipmentId;

    private String name;

    private String productionLineId;

    private String productionLineName;

    private Integer lowerLimit;

    private Integer status;

    private Integer bindStatus;

    private String remark;
}
