package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 
 * </p>
 *
 * @author 
 * @since 2022-01-10 14:29:42
 */
@Data
@TableName("t_pr_wp_equipment")
public class PrWpEquipmentDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 设备code
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 工艺路线编号
     */
    private String processCode;

    /**
     * 工序编号
     */
    private String workProcedureCode;

    /**
     * 工序序号
     */
    private Integer workProcedureSerialNum;


}
