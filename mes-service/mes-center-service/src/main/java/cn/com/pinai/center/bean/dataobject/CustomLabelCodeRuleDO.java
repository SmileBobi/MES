package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@Data
@TableName("custom_label_code_rule")
@EqualsAndHashCode(callSuper = true)
public class CustomLabelCodeRuleDO extends BaseDO {

    @TableId(type = IdType.AUTO)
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
