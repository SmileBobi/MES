package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.repository.CertificateApprovalUserRepository;
import cn.com.pinai.center.repository.CertificateRepository;
import cn.com.pinai.center.service.CertificateService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.BatchHandleResponseCode;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.batch.BatchHandler;
import cn.com.pinai.service.batch.BatchTypeAnnotation;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
* <p>
* 物料表 服务实现类
* </p>
*
* @author pinai
* @since 2024-01-17 15:21:09
*/
@Service
@BatchTypeAnnotation(BatchTypeEnum.CERTIFICATE)
public class CertificateServiceImpl implements CertificateService, BatchHandler<CertificateEntity> {

    @Resource
    private CertificateRepository certificateRepository;
    @Resource
    private CertificateApprovalUserRepository certificateApprovalUserRepository;
    @Resource
    private UserFeign userFeign;

    @Override
    public void add(CertificateEntity certificateEntity) {
        // TODO:校验重复、生成序列号
        certificateRepository.add(certificateEntity);
    }

    @Override
    public void edit(CertificateEntity certificateEntity) {
        certificateRepository.edit(certificateEntity);
    }

    @Override
    public PageResult<CertificateEntity> pageQuery(CertificateQueryEntity certificateQueryEntity, PageQueryEntity
    pageQueryEntity) {
        if (StrUtil.isNotBlank(certificateQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), certificateQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                certificateQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<CertificateEntity> pageResult = certificateRepository.pageQuery(certificateQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public CertificateEntity checkEntityExist(String identifyingId) {
        CertificateEntity entity = certificateRepository.getByCode(identifyingId);
        Assert.notNull(entity, BatchHandleResponseCode.INFO_IS_NULL, identifyingId);
        return entity;
    }

    @Override
    public void batchReviewHandler(CertificateEntity certificateEntity, String identifyingId) {
        //获取当前登录用户
        String userId = TokenHelper.getUserId();
        CertificateApprovalUserEntity userEntity = certificateApprovalUserRepository.getByUserId(userId);
        Assert.notNull(userEntity, BatchHandleResponseCode.USER_NO_PERMISSION, userEntity.getNickname());

        Assert.isFalse(certificateEntity.getBillState().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ALREADY_SUCCESS, identifyingId);

        if(userEntity.getDepartment().equals(ReviewStatusEnum.SUCCEED.getStatus())){//工程部
            Assert.isFalse(certificateEntity.getWorkBillState().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.USER_IS_REVIEW, userEntity.getNickname());
            certificateRepository.editWorkBillState(certificateEntity.getId(),ReviewStatusEnum.SUCCEED.getStatus());
            if(certificateEntity.getQaBillState().equals(ReviewStatusEnum.SUCCEED.getStatus())){
                certificateRepository.editBillState(certificateEntity.getId(),ReviewStatusEnum.SUCCEED.getStatus());
            }
        }else {
            Assert.isFalse(certificateEntity.getQaBillState().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.USER_IS_REVIEW, userEntity.getNickname());
            certificateRepository.editQaBillState(certificateEntity.getId(),ReviewStatusEnum.SUCCEED.getStatus());
            if(certificateEntity.getWorkBillState().equals(ReviewStatusEnum.SUCCEED.getStatus())){
                certificateRepository.editBillState(certificateEntity.getId(),ReviewStatusEnum.SUCCEED.getStatus());
            }
        }
    }

    @Override
    public void batchAgainstReviewHandler(CertificateEntity certificateEntity, String identifyingId) {
        Assert.isFalse(certificateEntity.getBillState().equals(ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ALREADY_SUCCESS, identifyingId);
        certificateRepository.editWorkBillState(certificateEntity.getId(),ReviewStatusEnum.FAIL.getStatus());
        certificateRepository.editQaBillState(certificateEntity.getId(),ReviewStatusEnum.FAIL.getStatus());
        certificateRepository.editBillState(certificateEntity.getId(),ReviewStatusEnum.FAIL.getStatus());
    }


    @Override
    public CertificateEntity detail(String materialCode) {
        return certificateRepository.getByCode(materialCode);
    }
}