package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 生产线
 *
 * @author pinai
 * @date 2021/12/17
 */
@TableName("t_production_line")
@EqualsAndHashCode(callSuper = true)
@Data
public class ProductionLineDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String productionLineId;

    private String machineTypeId;

    private String name;

    private String remark;

    private String status;
}
