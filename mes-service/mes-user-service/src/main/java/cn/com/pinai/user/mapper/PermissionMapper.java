package cn.com.pinai.user.mapper;

import cn.com.pinai.user.bean.dataobject.PermissionDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 许可映射器
 *
 * @author pinai
 * @date 2021/12/24
 */
public interface PermissionMapper extends BaseMapper<PermissionDO> {

    /**
     * 获得批准通过角色id列表
     *
     * @param roleId 角色id
     * @return {@link List<PermissionDO>}
     */
    @Select("SELECT p.* FROM t_sys_role_permission AS rp LEFT JOIN t_sys_permission AS p ON rp.permission_id = p.permission_id  WHERE enable_state = 1 AND rp.role_id =  #{roleId}")
    List<PermissionDO> rolePermission(@Param("roleId") String roleId);
}
