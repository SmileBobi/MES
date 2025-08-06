package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.CertificateApprovalUserDO;
import cn.com.pinai.center.bean.dataobject.CertificateDO;
import cn.com.pinai.center.bean.dataobject.CertificateUploadFileDO;
import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.entity.CertificateUploadFileEntity;
import cn.com.pinai.center.bean.entity.CertificateUploadFileQueryEntity;
import cn.com.pinai.center.converter.CertificateUploadFileConverter;
import cn.com.pinai.center.mapper.CertificateUploadFileMapper;
import cn.com.pinai.center.repository.CertificateUploadFileRepository;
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
    * 证书上传文件表 数据操作层
    * </p>
*
* @author pinai
* @since 2024-01-17 15:21:24
*/
@Repository
public class CertificateUploadFileRepositoryImpl  extends ServiceImpl<CertificateUploadFileMapper, CertificateUploadFileDO> implements
CertificateUploadFileRepository {

    @Resource
    private CertificateUploadFileConverter certificateUploadFileConverter;

    @Override
    public boolean add(CertificateUploadFileEntity certificateUploadFileEntity) {
        CertificateUploadFileDO certificateUploadFileDO = certificateUploadFileConverter.entityToDo
(certificateUploadFileEntity);
        return super.save(certificateUploadFileDO);
    }

    @Override
    public boolean edit(CertificateUploadFileEntity certificateUploadFileEntity) {
        LambdaUpdateWrapper<CertificateUploadFileDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new CertificateUploadFileDO(), updateWrapper);
    }

    @Override
    public PageResult<CertificateUploadFileEntity> pageQuery(CertificateUploadFileQueryEntity certificateUploadFileQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<CertificateUploadFileDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(certificateUploadFileQueryEntity);
        Page<CertificateUploadFileDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return certificateUploadFileConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<CertificateUploadFileEntity> list(CertificateUploadFileQueryEntity certificateUploadFileQueryEntity) {
        LambdaQueryWrapper<CertificateUploadFileDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(certificateUploadFileQueryEntity);
        return certificateUploadFileConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delById(Integer id) {
        LambdaQueryWrapper<CertificateUploadFileDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CertificateUploadFileDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public List<CertificateUploadFileEntity> queryListByCertificateId(String certificateId) {
        LambdaQueryWrapper<CertificateUploadFileDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(CertificateUploadFileDO::getCertificateId,certificateId);
        return certificateUploadFileConverter.dosToEntities(super.list(lambdaQueryWrapper));
    }

    @Override
    public CertificateUploadFileEntity getById(Integer id) {
        LambdaQueryWrapper<CertificateUploadFileDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CertificateUploadFileDO::getId,id);
        return certificateUploadFileConverter.doToEntity(super.getOne(queryWrapper));
    }
}