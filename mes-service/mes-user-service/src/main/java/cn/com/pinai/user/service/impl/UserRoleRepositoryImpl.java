package cn.com.pinai.user.service.impl;

import cn.com.pinai.user.bean.dataobject.UserRoleDO;
import cn.com.pinai.user.mapper.UserRoleMapper;
import cn.com.pinai.user.repository.UserRoleRepository;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRoleRepositoryImpl extends ServiceImpl<UserRoleMapper, UserRoleDO> implements UserRoleRepository {


    @Override
    public boolean deleteUserBindRole(String userId) {
        LambdaQueryWrapper<UserRoleDO> queryWrapper = Wrappers.lambdaQuery(UserRoleDO.class);
        queryWrapper.eq(UserRoleDO::getUserId, userId);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean addUserBindRole(String userId, List<String> roles) {
        for (String role : roles) {
            UserRoleDO entity = new UserRoleDO();
            entity.setRoleId(role);
            entity.setUserId(userId);
            super.save(entity);
        }
        return Boolean.TRUE;
    }
}
