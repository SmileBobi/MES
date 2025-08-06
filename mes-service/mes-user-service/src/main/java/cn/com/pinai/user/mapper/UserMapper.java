package cn.com.pinai.user.mapper;

import cn.com.pinai.user.bean.dataobject.UserDO;
import cn.com.pinai.user.bean.entity.UserEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface UserMapper extends BaseMapper<UserDO> {

    /**
     * 获取用户
     * @param nickname
     * @return
     */
    @Select("        SELECT" +
            "            user_id,nickname,password,status,phone,create_time,create_user,update_user,update_time\n" +
            "        FROM t_sys_user" +
            "        WHERE" +
            "            nickname like concat('%',#{nickname},'%')")
    List<UserEntity> getUserListByNickname(String nickname);

    /**
     * 获取用户列表
     * @param userIds
     * @return
     */
    @Select({"<script>",
            "        select user_id,nickname,password,status,phone,create_time,create_user,update_user,update_time" +
            "        FROM t_sys_user" +
            "        WHERE" +
            "            user_id in" +
            "            <foreach collection='list' index='index' item='userId' open='(' separator=','  close=')' >" +
            "                #{userId}" +
            "            </foreach>" +
            "</script>"
    })
    List<UserEntity> getUserListByIds(List<String> userIds);

    @Update("UPDATE t_sys_user SET login_attempts = #{loginAttempts}, locked = #{locked} WHERE user_id = #{userId}")
    boolean updateLoginAttempts(@Param("userId") String userId,
                                @Param("loginAttempts") Integer loginAttempts,
                                @Param("locked") Integer locked);
}
