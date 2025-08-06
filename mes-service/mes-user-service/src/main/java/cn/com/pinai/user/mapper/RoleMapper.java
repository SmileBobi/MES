package cn.com.pinai.user.mapper;

import cn.com.pinai.user.bean.dataobject.RoleDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface RoleMapper extends BaseMapper<RoleDO> {

    /**
     * 选择角色的用户id列表
     *
     * @param userId 用户id
     * @return {@link List<RoleDO>}
     */
    @Select("SELECT distinct role.* FROM t_sys_user as user  INNER JOIN t_sys_user_role ur ON user.user_id = ur.user_id INNER JOIN t_sys_role role ON ur.role_id = role.role_id WHERE  user.status=1 and role.enable_state=1 and user.user_id = #{userId}")
    List<RoleDO> getRoleListByUserId(@Param("userId") String userId);
}
