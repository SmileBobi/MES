package cn.com.pinai.user.repository;

import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.user.bean.entity.RoleEntity;
import cn.com.pinai.user.bean.entity.RoleQueryEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface RoleRepository {

    List<RoleEntity> getRoleListByUserId(@Param("userId") String userId);

    boolean add(RoleEntity roleEntity);

    boolean edit(RoleEntity editReqToEntity);

    boolean delete(String roleId);

    List<RoleEntity> getRoleList();

    PageResult<RoleEntity> pageQuery(RoleQueryEntity entity);
}
