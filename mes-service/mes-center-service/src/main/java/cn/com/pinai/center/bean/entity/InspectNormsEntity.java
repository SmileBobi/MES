package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 检验规格
* </p>
*
* @author pinai
* @since 2024-05-21 15:34:44
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class InspectNormsEntity extends ObjectEntity {


    private Integer id;

    /**
     * 检验项编码
     */
    private String inspectCode;

    /**
     * 检验项名称
     */
    private String inspectName;

    /**
     * 方法/仪器
     */
    private String method;

    /**
     * 检验规格
     */
    private String norms;
    /**
     * 所属料号
     */
    private String materialCode;

}