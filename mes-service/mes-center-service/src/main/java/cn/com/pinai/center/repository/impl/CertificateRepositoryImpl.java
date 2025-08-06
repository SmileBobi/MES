package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.CertificateDO;
import cn.com.pinai.center.bean.entity.CertificateEntity;
import cn.com.pinai.center.bean.entity.CertificateQueryEntity;
import cn.com.pinai.center.converter.CertificateConverter;
import cn.com.pinai.center.mapper.CertificateMapper;
import cn.com.pinai.center.repository.CertificateRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
* <p>
    * 物料表 数据操作层
    * </p>
*
* @author pinai
* @since 2024-01-17 15:21:09
*/
@Repository
public class CertificateRepositoryImpl  extends ServiceImpl<CertificateMapper, CertificateDO> implements
CertificateRepository {

    @Resource
    private CertificateConverter certificateConverter;

    @Override
    public Integer add(CertificateEntity certificateEntity) {
        CertificateDO certificateDO = certificateConverter.entityToDo
(certificateEntity);
        super.save(certificateDO);
        return certificateDO.getId();
    }

    @Override
    public boolean edit(CertificateEntity certificateEntity) {
        LambdaUpdateWrapper<CertificateDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new CertificateDO(), updateWrapper);
    }

    @Override
    public PageResult<CertificateEntity> pageQuery(CertificateQueryEntity certificateQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<CertificateDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(certificateQueryEntity);
        Page<CertificateDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return certificateConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<CertificateEntity> list(CertificateQueryEntity certificateQueryEntity) {
        LambdaQueryWrapper<CertificateDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(certificateQueryEntity);
        return certificateConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public CertificateEntity getByCode(String materialCode) {
        LambdaQueryWrapper<CertificateDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CertificateDO::getCode,materialCode);
        return certificateConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean editWorkBillState(Integer id,Integer billState) {
        LambdaUpdateWrapper<CertificateDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CertificateDO::getId,id);
        // TODO:修改项
        if(ReviewStatusEnum.SUCCEED.getStatus().equals(billState)){
            updateWrapper.set(CertificateDO::getWorkProcessUser, TokenHelper.getUserId());
            updateWrapper.set(CertificateDO::getWorkProcessTime,new Date());
        }else{
            updateWrapper.set(CertificateDO::getWorkProcessUser, null);
            updateWrapper.set(CertificateDO::getWorkProcessTime,null);
        }
        updateWrapper.set(CertificateDO::getWorkBillState,billState);
        return super.update(new CertificateDO(), updateWrapper);
    }

    @Override
    public boolean editQaBillState(Integer id,Integer billState) {
        LambdaUpdateWrapper<CertificateDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CertificateDO::getId,id);
        // TODO:修改项
        if(ReviewStatusEnum.SUCCEED.getStatus().equals(billState)){
            updateWrapper.set(CertificateDO::getQaProcessUser, TokenHelper.getUserId());
            updateWrapper.set(CertificateDO::getQaProcessTime,new Date());
        }else{
            updateWrapper.set(CertificateDO::getQaProcessUser, null);
            updateWrapper.set(CertificateDO::getQaProcessTime,null);
        }
        updateWrapper.set(CertificateDO::getQaBillState,billState);
        return super.update(new CertificateDO(), updateWrapper);
    }

    @Override
    public boolean editBillState(Integer id,Integer billState) {
        LambdaUpdateWrapper<CertificateDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CertificateDO::getId,id);
        // TODO:修改项
        if(ReviewStatusEnum.SUCCEED.getStatus().equals(billState)){
            updateWrapper.set(CertificateDO::getProcessTime,new Date());
        }else{
            updateWrapper.set(CertificateDO::getProcessTime,null);
        }

        updateWrapper.set(CertificateDO::getBillState,billState);
        return super.update(new CertificateDO(), updateWrapper);
    }

    @Override
    public boolean editFileNum(Integer id, int fileNum) {
        LambdaUpdateWrapper<CertificateDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CertificateDO::getId,id);
        updateWrapper.set(CertificateDO::getFileNum,fileNum);
        return super.update(new CertificateDO(), updateWrapper);
    }

    @Override
    public CertificateEntity getById(Integer id) {
        LambdaQueryWrapper<CertificateDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CertificateDO::getId,id);
        return certificateConverter.doToEntity(super.getOne(queryWrapper));
    }
}