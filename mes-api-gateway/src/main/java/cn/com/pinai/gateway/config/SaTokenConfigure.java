package cn.com.pinai.gateway.config;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.core.constant.GlobalConstant;
import cn.dev33.satoken.reactor.context.SaReactorSyncHolder;
import cn.dev33.satoken.reactor.filter.SaReactorFilter;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.server.ServerWebExchange;

@Configuration
@Slf4j
public class SaTokenConfigure {
    // 注册 Sa-Token全局过滤器
    @Bean
    public SaReactorFilter getSaReactorFilter() {
        return new SaReactorFilter()
                // 拦截地址
                .addInclude("/**")
                // 开放地址
                .addExclude(GlobalConstant.AuthenticationConstant.WHITE_LIST_URL)
                // 鉴权方法：每次访问进入
                .setAuth(obj -> {
                    ServerWebExchange context = SaReactorSyncHolder.getContext();
                    StpUtil.checkLogin();
                    ServerHttpRequest newRequest = context.getRequest().mutate().headers(headers -> {
                        headers.set(GlobalConstant.AuthenticationConstant.USER_NAME_HEADER, StpUtil.getSession().getModel(GlobalConstant.AuthenticationConstant.USER_NAME_HEADER, String.class));
                        headers.set(GlobalConstant.AuthenticationConstant.USERID_HEADER, StpUtil.getLoginIdAsString());

                    }).build();
                    ServerWebExchange newExchange = context.mutate().request(newRequest).build();
                    SaReactorSyncHolder.setContext(newExchange);
                })
                // 异常处理方法：每次setAuth函数出现异常时进入
                .setError(e -> {
                    ServerWebExchange context = SaReactorSyncHolder.getContext();
                    context.getResponse().getHeaders().set(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
                    return JSONUtil.toJsonStr(Response.fail(CommonResponseCode.NO_LOGIN));
                });
    }
}
