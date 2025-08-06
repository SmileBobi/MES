package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 
* </p>
*
* @author 
* @since 2022-01-04 10:46:59
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class PrWorkProcedureQueryEntity extends ObjectEntity {
    /**
     * 工艺路线编号
     */
    private String processCode;
}