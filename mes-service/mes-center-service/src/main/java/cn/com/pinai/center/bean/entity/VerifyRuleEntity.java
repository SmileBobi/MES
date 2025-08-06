package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 序列号编码规则表
* </p>
*
* @author pinai
* @since 2024-04-16 15:51:27
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class VerifyRuleEntity extends ObjectEntity {


    private Integer id;

    /**
     * 料号
     */
    private String type;

    /**
     * 标记
     */
    private String flag;

    /**
     * 索引
     */
    private Integer subscript;

}