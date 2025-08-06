package cn.com.pinai.center.relation;

import cn.com.pinai.center.bean.entity.UserEntity;
import cn.com.pinai.center.bean.entity.UserQueryEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.center.converter.UserEntityConverter;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.service.relation.RelationService;
import cn.com.pinai.service.relation.annotation.RelationHandler;
import cn.com.pinai.user.api.req.UserQueryReq;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Component
public class UserRelationService implements RelationService {

    @Resource
    private UserFeign userFeign;
    @Resource
    private UserEntityConverter userEntityConverter;

    @RelationHandler(RelationHandlerIdentifier.USER_INFO)
    public List<UserEntity> getUserInfo(UserQueryEntity userQueryEntity) {
        UserQueryReq userQueryReq = userEntityConverter.userQueryEntityToReq(userQueryEntity);
        Response<List<UserOutInfo>> response = userFeign.getUserList(userQueryReq);
        if (response.isSuccess()) {
            return userEntityConverter.userOutInfoListToEntities(response.getData());
        }
        // TODO:异常处理
        return Collections.emptyList();
    }

}
