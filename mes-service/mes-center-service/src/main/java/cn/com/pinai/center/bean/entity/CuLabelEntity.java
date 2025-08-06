package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* cu标签
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class CuLabelEntity extends ObjectEntity {


    private Long id;

    /**
     * 物料产品编码 / 产品序列号
     */
    private String materialProductionCode;

    /**
     * cu1标签
     */
    private String cu1;

    /**
     * cu2标签
     */
    private String cu2;

    /**
     * cu3标签
     */
    private String cu3;

    /**
     * cu4标签
     */
    private String cu4;

    /**
     * cu5标签
     */
    private String cu5;

    /**
     * cu6标签
     */
    private String cu6;

    /**
     * cu7标签
     */
    private String cu7;

}