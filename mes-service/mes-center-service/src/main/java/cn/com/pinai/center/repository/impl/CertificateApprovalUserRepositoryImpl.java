package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.CertificateApprovalUserDO;
import cn.com.pinai.center.bean.entity.CertificateApprovalUserEntity;
import cn.com.pinai.center.bean.entity.CertificateApprovalUserQueryEntity;
import cn.com.pinai.center.converter.CertificateApprovalUserConverter;
import cn.com.pinai.center.mapper.CertificateApprovalUserMapper;
import cn.com.pinai.center.repository.CertificateApprovalUserRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
    * 证书审批人表 数据操作层
    * </p>
*
* @author pinai
* @since 2024-01-15 14:27:17
*/
@Repository
public class CertificateApprovalUserRepositoryImpl extends ServiceImpl<CertificateApprovalUserMapper, CertificateApprovalUserDO> implements
CertificateApprovalUserRepository {

    @Resource
    private CertificateApprovalUserConverter certificateApprovalUserConverter;

    @Override
    public boolean add(CertificateApprovalUserEntity certificateApprovalUserEntity) {
        CertificateApprovalUserDO certificateApprovalUserDO = certificateApprovalUserConverter.entityToDo
(certificateApprovalUserEntity);
        return super.save(certificateApprovalUserDO);
    }

    @Override
    public boolean edit(CertificateApprovalUserEntity certificateApprovalUserEntity) {
        LambdaUpdateWrapper<CertificateApprovalUserDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        updateWrapper.eq(CertificateApprovalUserDO::getId,certificateApprovalUserEntity.getId());
        updateWrapper.set(CertificateApprovalUserDO::getUserId,certificateApprovalUserEntity.getUserId());
        updateWrapper.set(CertificateApprovalUserDO::getNickname,certificateApprovalUserEntity.getNickname());
        updateWrapper.set(CertificateApprovalUserDO::getPhone,certificateApprovalUserEntity.getPhone());
        updateWrapper.set(CertificateApprovalUserDO::getDepartment,certificateApprovalUserEntity.getDepartment());
        return super.update(new CertificateApprovalUserDO(), updateWrapper);
    }

    @Override
    public PageResult<CertificateApprovalUserEntity> pageQuery(CertificateApprovalUserQueryEntity certificateApprovalUserQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<CertificateApprovalUserDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(certificateApprovalUserQueryEntity);
        Page<CertificateApprovalUserDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return certificateApprovalUserConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<CertificateApprovalUserEntity> list(CertificateApprovalUserQueryEntity certificateApprovalUserQueryEntity) {
        LambdaQueryWrapper<CertificateApprovalUserDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(certificateApprovalUserQueryEntity);
        return certificateApprovalUserConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public CertificateApprovalUserEntity getByPhone(String phone) {
        LambdaQueryWrapper<CertificateApprovalUserDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(CertificateApprovalUserDO::getPhone,phone);
        return certificateApprovalUserConverter.doToEntity(super.getOne(lambdaQueryWrapper));
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<CertificateApprovalUserDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(CertificateApprovalUserDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public CertificateApprovalUserEntity getByUserId(String userId) {
        LambdaQueryWrapper<CertificateApprovalUserDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(CertificateApprovalUserDO::getUserId,userId);
        return certificateApprovalUserConverter.doToEntity(super.getOne(lambdaQueryWrapper));
    }
}