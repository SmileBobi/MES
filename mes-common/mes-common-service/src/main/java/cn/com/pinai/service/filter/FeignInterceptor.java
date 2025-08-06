package cn.com.pinai.service.filter;

import cn.com.pinai.core.constant.GlobalConstant;
import cn.com.pinai.core.helper.TokenHelper;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class FeignInterceptor implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate requestTemplate) {
        log.info("feign interceptor executing");
        requestTemplate.header(GlobalConstant.AuthenticationConstant.USERID_HEADER, TokenHelper.getUserId());
    }
}
