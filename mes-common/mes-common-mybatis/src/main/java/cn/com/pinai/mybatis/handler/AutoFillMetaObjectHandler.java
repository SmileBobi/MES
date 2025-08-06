package cn.com.pinai.mybatis.handler;

import cn.com.pinai.core.helper.TokenHelper;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Date;

@Component
@Slf4j
public class AutoFillMetaObjectHandler implements MetaObjectHandler {
    @Override
    public void insertFill(MetaObject metaObject) {
        log.info("start insert fill ....");
        Date now = new Date();
        this.strictInsertFill(metaObject, "createTime", Date.class, now);
        this.strictInsertFill(metaObject, "updateTime", Date.class, now);

        /**
         * 避免以下两种情况，增加上下文内容判断
         * 是否在带有 @Async 注解的方法中调用了 Sa-Token 的API
         * 是否在一些丢失web上下文的子线程中调用了 Sa-Token 的API，例如 MyBatis-Plus 的 insertFill 自动填充
         */
        ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if(servletRequestAttributes != null) {
            if (metaObject.hasSetter("createUser")) {
                this.setUserName(metaObject, "createUser");
            }
            if(metaObject.hasSetter("updateUser")){
                this.setUserName(metaObject, "updateUser");
            }
        }
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        log.info("start update fill ....");
        this.strictUpdateFill(metaObject, "updateTime", Date.class, new Date());
        ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if(servletRequestAttributes != null) {
            this.setUserName(metaObject, "createUser");
        }
    }

    private void setUserName(MetaObject metaObject, String metaType) {

        String userId = TokenHelper.getUserId();
        if (StrUtil.isNotBlank(userId)) {
            this.strictInsertFill(metaObject, metaType, String.class, userId);
        }
    }
}
