package cn.com.pinai.user.controller;

import cn.com.pinai.cache.CacheManager;
import cn.com.pinai.center.api.feign.EquipmentOperationFeign;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.UserSessionEntity;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.GlobalConstant;
import cn.com.pinai.core.exception.AuthenticationFailureException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.user.bean.api.req.AuthEmailUserReq;
import cn.com.pinai.user.bean.api.req.AuthUserReq;
import cn.com.pinai.user.bean.api.resp.TokenOutInfo;
import cn.com.pinai.user.bean.entity.UserEntity;
import cn.com.pinai.user.constant.UserResponseCode;
import cn.com.pinai.user.service.UserAuthServiceI;
import cn.com.pinai.user.service.UserServiceI;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Random;

@RestController
@RequestMapping("/user/auth")
@Api(tags = "鉴权控制器")
public class AuthController {

    @Resource
    private UserAuthServiceI userAuthServiceI;
    @Resource
    private UserServiceI userServiceI;

    @Resource
    private EquipmentOperationFeign equipmentOperationFeign;

    @Resource
    private CacheManager cacheManager;

    @Value("${spring.mail.username}")
    private String from;

    @Autowired
    private JavaMailSender mailSender;

    // 发送验证码
    @PostMapping("/sendCode")
    public Response sendCode(@RequestParam(value = "email") String email) {
        UserEntity user = userServiceI.loadUserByEmail(email);
        Assert.notNull(user, AuthenticationFailureException::new);
        Assert.isFalse(user.getLocked() == 1, UserResponseCode.USER_IS_LOCKED);
        // 生成6位验证码
        String code = String.format("%06d", new Random().nextInt(999999));
        // 存储到Redis (5分钟有效期)
        cacheManager.set(email, code, 300);
        // 发送邮件
        sendEmail(email, "Your Login Verification Code",
                "Your verification code is: " + code + "\nThis code will expire in 5 minutes.");
        return Response.OK_VOID;
    }

    private void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }

    @PostMapping(value = "emailLogin")
    @LogAnnotation
    public Response<TokenOutInfo> emailLogin(@RequestBody @Validated AuthEmailUserReq loginUserReq) {
        UserEntity userEntity = userAuthServiceI.emailLogin(loginUserReq);
        // 获取登录信息
        SaTokenInfo tokenInfo = StpUtil.getTokenInfo();
        TokenOutInfo token = TokenOutInfo.builder()
                .tokenName(GlobalConstant.AuthenticationConstant.TOKEN_HEADER)
                .tokenValue(tokenInfo.getTokenValue())
                .userId(userEntity.getUserId())
                .nickname(userEntity.getNickname())
                .build();
        return Response.ok(token);
    }

    @PostMapping(value = "login")
    @LogAnnotation
    public Response<TokenOutInfo> login(@RequestBody @Validated AuthUserReq loginUserReq) {
        UserEntity userEntity = userAuthServiceI.login(loginUserReq);
        // 获取登录信息
        SaTokenInfo tokenInfo = StpUtil.getTokenInfo();
        TokenOutInfo token = TokenOutInfo.builder()
                .tokenName(GlobalConstant.AuthenticationConstant.TOKEN_HEADER)
                .tokenValue(tokenInfo.getTokenValue())
                .userId(userEntity.getUserId())
                .nickname(userEntity.getNickname())
                .build();
        return Response.ok(token);
    }

    @PostMapping(value = "equipmentLogin")
    public Response<Boolean> equipmentLogin(@RequestParam("loginReq") String loginReq) {
        return Response.ok(userAuthServiceI.equipmentLogin(loginReq));
    }

    @PostMapping(value = "logout")
    public Response logout() {
        UserSessionEntity userInfo = TokenHelper.getUserInfo();
        //if (ObjectUtil.isNotNull(userInfo)) {
        //    if (ObjectUtil.isNotNull(userInfo.getEquipmentBindInfo())) {
        //        equipmentOperationFeign.unbind(userInfo.getEquipmentBindInfo().getOperationId());
        //    }
        //}
        StpUtil.logoutByTokenValue(StpUtil.getTokenValue());
        return Response.OK_VOID;
    }
}
