package cn.com.pinai.user.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 角色
 *
 * @author pinai
 * @date 2021/12/24
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_sys_role")
public class RoleDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String roleId;

    private String name;

    private Integer type;

    private Boolean enableState;

    private String description;
}
