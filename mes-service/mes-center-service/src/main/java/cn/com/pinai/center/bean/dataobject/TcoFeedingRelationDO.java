package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * TCO料号型号关联
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_feeding_relation", autoResultMap = true)
public class TcoFeedingRelationDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String materialCode;

    private String model;

    private Integer length;

}
