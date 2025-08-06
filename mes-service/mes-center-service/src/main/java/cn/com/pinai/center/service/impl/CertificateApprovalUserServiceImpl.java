package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.CertificateApprovalUserEntity;
import cn.com.pinai.center.bean.entity.CertificateApprovalUserQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.EquipmentResponseCode;
import cn.com.pinai.center.repository.CertificateApprovalUserRepository;
import cn.com.pinai.center.service.CertificateApprovalUserService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.bean.entity.UserEntity;
import cn.com.pinai.user.feign.UserFeign;
import cn.com.pinai.user.service.UserServiceI;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
* <p>
* 证书审批人表 服务实现类
* </p>
*
* @author pinai
* @since 2024-01-15 14:27:17
*/
@Service
public class CertificateApprovalUserServiceImpl implements CertificateApprovalUserService {

    @Resource
    private CertificateApprovalUserRepository certificateApprovalUserRepository;

    @Resource
    private UserServiceI userService;

    @Resource
    private UserFeign userFeign;

    @Override
    public void add(CertificateApprovalUserEntity certificateApprovalUserEntity) {
        String userId = certificateApprovalUserEntity.getUserId();
        // TODO:校验重复、生成序列号
        CertificateApprovalUserEntity certificateApprovalUser =certificateApprovalUserRepository.getByUserId(userId);
        Assert.isNull(certificateApprovalUser, BasicDataResponseCode.USER_EXIST, userId);

        UserEntity userEntity = userService.getByUserId(userId);
        certificateApprovalUserEntity.setUserId(userEntity.getUserId());
        certificateApprovalUserEntity.setNickname(userEntity.getNickname());
        certificateApprovalUserEntity.setPhone(userEntity.getPhone());
        certificateApprovalUserRepository.add(certificateApprovalUserEntity);
    }

    @Override
    public void edit(CertificateApprovalUserEntity certificateApprovalUserEntity) {
        String phone = certificateApprovalUserEntity.getPhone();
        CertificateApprovalUserEntity certificateApprovalUser =certificateApprovalUserRepository.getByPhone(phone);

        if(certificateApprovalUser != null){
            Assert.isTrue(certificateApprovalUserEntity.getId().equals(certificateApprovalUser.getId()), BasicDataResponseCode.PHONE_EXIST, phone);
        }
        UserEntity userEntity = userService.getUserByPhone(phone);
        certificateApprovalUserEntity.setUserId(userEntity.getUserId());
        certificateApprovalUserEntity.setNickname(userEntity.getNickname());
        certificateApprovalUserRepository.edit(certificateApprovalUserEntity);
    }

    @Override
    public PageResult<CertificateApprovalUserEntity> pageQuery(CertificateApprovalUserQueryEntity certificateApprovalUserQueryEntity, PageQueryEntity
    pageQueryEntity) {
        if (StrUtil.isNotBlank(certificateApprovalUserQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), certificateApprovalUserQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                certificateApprovalUserQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<CertificateApprovalUserEntity> pageResult = certificateApprovalUserRepository.pageQuery(certificateApprovalUserQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public void delete(String id) {
        certificateApprovalUserRepository.delete(id);
    }
}