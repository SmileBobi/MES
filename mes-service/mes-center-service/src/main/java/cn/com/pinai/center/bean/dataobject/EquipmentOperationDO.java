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
 * @author
 * @since 2022-01-11 20:06:35
 */
@Data
@TableName("t_equipment_operation")
public class EquipmentOperationDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 操作编号
     */
    private String operationId;

    /**
     * 设备编号
     */
    private String equipmentId;

    /**
     * 状态:已经绑定、解除绑定
     */
    private Integer status;

    private String createUserId;

    private String createUser;

    private String updateUser;

    private String updateUserId;
}
