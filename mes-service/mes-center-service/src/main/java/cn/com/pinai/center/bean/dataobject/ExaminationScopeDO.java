package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author ljz
 * @date 2024/10/10
 * @description 考察范围表
 */
@TableName(value = "t_examination_scope", autoResultMap = true)
@Data
public class ExaminationScopeDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 范围编码
     */
    private String scopeId;

    /**
     * 范围名称
     */
    private String scopeName;

    /**
     * 范围名称
     */
    private String machineTypeName;
}
