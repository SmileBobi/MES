package cn.com.pinai.config;


import cn.com.pinai.core.constant.GlobalConstant;
import cn.com.pinai.core.exception.NotLoginException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.interceptor.UserHandlerInterceptor;
import cn.dev33.satoken.interceptor.SaRouteInterceptor;
import cn.dev33.satoken.stp.StpUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@Slf4j
public class SaTokenConfigure implements WebMvcConfigurer {

    @Autowired
    private UserHandlerInterceptor userHandlerInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(userHandlerInterceptor);
        registry.addInterceptor(new SaRouteInterceptor((req, res, handler) -> {
            Assert.isTrue(StpUtil.isLogin(), NotLoginException::new);
        })).addPathPatterns("/**").excludePathPatterns(GlobalConstant.AuthenticationConstant.WHITE_LIST_URL);
    }
}
