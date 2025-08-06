package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;

/**
 * @author linpl
 */
@Data
public class CustomLabelCodeRuleEntity extends ObjectEntity {

    private Long id;

    /**
     * 客户料号
     */
    private String customCode;

    /**
     * 间隔符
     */
    private String intervalSymbol;

    /**
     * 客户料号位置
     */
    private String customCodePosition;

    /**
     * 客户料号是否需截取
     */
    private String customCodeIsNeedSubstr;

    /**
     * 客户料号截取位置（起始字符，截取位数）
     */
    private String customCodeSubstrPosition;

    /**
     * 数量位置
     */
    private String countPosition;

    /**
     * 数量是否需要截取
     */
    private String countIsNeedSubstr;

    /**
     * 数量截取位置（起始字符，截取位数）
     */
    private String countSubstrPosition;

}
