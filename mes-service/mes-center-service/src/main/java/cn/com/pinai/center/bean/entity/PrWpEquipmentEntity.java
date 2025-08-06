package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import java.util.Date;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 
* </p>
*
* @author 
* @since 2022-01-10 14:29:42
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class PrWpEquipmentEntity extends ObjectEntity {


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

}