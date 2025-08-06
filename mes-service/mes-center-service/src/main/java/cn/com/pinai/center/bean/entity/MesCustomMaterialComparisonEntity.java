package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

/**
 * @author linpl
 */
@Data
public class MesCustomMaterialComparisonEntity extends ObjectEntity {

    private Long id;

    private String serialNumber;

    private String customId;

    private String factoryMaterialNumber;

    private String customMaterialNumber;

    private String specification;

    private String printNumber;

}
