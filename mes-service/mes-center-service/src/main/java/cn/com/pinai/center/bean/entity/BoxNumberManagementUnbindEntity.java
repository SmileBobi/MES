package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

/**
 * @author ljz
 */
@Data
public class BoxNumberManagementUnbindEntity extends ObjectEntity {

    private Long id;

    private String boxNumber;

    private String workProcedureCode;

    private String workProcedureName;

}
