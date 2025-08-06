package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * TCO标签打印
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_label_comparison", autoResultMap = true)
public class LabelComparisonDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String customCode;

    private String customLabel;

    private String factoryLabel;

    private Double customLabelCount;

    private Integer result;

}
