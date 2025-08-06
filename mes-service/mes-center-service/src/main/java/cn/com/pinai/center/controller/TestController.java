package cn.com.pinai.center.controller;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.UserDetailOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/center/test")
@Slf4j
public class TestController {

    @Resource
    private UserFeign userFeign;

    @PostMapping(value = "getUserInfo")
    public Response<String> getUserInfo() {
        Response<UserDetailOutInfo> currentUser = userFeign.getCurrentUserInfo();
        log.info("response : {}", currentUser);
        log.info("TestController.getUserInfo() executing");
        return Response.ok("ok");
    }

}
