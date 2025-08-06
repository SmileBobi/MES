package cn.com.pinai.interceptor;

import cn.com.pinai.cache.CacheKeyPrefixEnum;
import cn.com.pinai.core.bean.entity.UserSessionEntity;
import cn.com.pinai.core.constant.GlobalConstant;
import cn.com.pinai.core.helper.UserThreadLocalHelper;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 用户处理程序拦截器
 *
 * @author pinai
 * @date 2021/12/30
 */
@Component
@Slf4j
public class UserHandlerInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (StpUtil.isLogin()) {
            String userId = StpUtil.getLoginIdAsString();
            String userName = StpUtil.getSession().getModel(GlobalConstant.AuthenticationConstant.USER_NAME_HEADER, String.class);
            UserSessionEntity userSession = StpUtil.getSession().getModel(CacheKeyPrefixEnum.USER_INFO.getPrefix(),
                    UserSessionEntity.class);
            if (ObjectUtil.isNotNull(userSession)) {
                UserThreadLocalHelper.setUserInfo(userSession);
            }
            if (StrUtil.isNotBlank(userId) && (StrUtil.isNotBlank(userName))) {
                UserThreadLocalHelper.setUserId(userId);
                UserThreadLocalHelper.setUserName(userName);
            }
        }
        return Boolean.TRUE;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        UserThreadLocalHelper.removeUserId();
        UserThreadLocalHelper.removeUserName();
        UserThreadLocalHelper.removeUserInfo();
    }
}
