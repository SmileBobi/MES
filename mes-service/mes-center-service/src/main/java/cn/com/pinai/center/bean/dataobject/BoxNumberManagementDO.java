package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_box_number_management", autoResultMap = true)
public class BoxNumberManagementDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String boxNumber;

    private Integer status;

    private Integer daysAllowed;

    private String dateAllowed;

    private Integer unbindStatus;

    private String workProcedureCode;

    private String workProcedureName;

    /**
     * 是否锁定(1:锁定，0：未锁定)
     */
    private String isLock;
}
