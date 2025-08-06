package cn.com.pinai.core.helper;

import cn.com.pinai.core.bean.entity.UserSessionEntity;
import cn.com.pinai.core.constant.GlobalConstant;
import cn.com.pinai.core.enums.CacheKeyPrefixEnum;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

public class TokenHelper {
    public static String getUserId() {
        if(StringUtils.isBlank(UserThreadLocalHelper.getUserId())){
            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if(servletRequestAttributes != null) {
                if(StringUtils.isNotBlank(StpUtil.getLoginIdAsString())){
                    return StpUtil.getLoginIdAsString();
                }
            }
        }
        return UserThreadLocalHelper.getUserId();
    }

    public static String getUsername() {
        if(StringUtils.isBlank(UserThreadLocalHelper.getUserName())){
            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if(servletRequestAttributes != null) {
                String userName = StpUtil.getSession().getModel(GlobalConstant.AuthenticationConstant.USER_NAME_HEADER, String.class);
                if(StringUtils.isNotBlank(userName)){
                    return userName;
                }
            }
        }
        return UserThreadLocalHelper.getUserName();
    }

    public static UserSessionEntity getUserInfo() {
        return UserThreadLocalHelper.getUserInfo();
    }
}
