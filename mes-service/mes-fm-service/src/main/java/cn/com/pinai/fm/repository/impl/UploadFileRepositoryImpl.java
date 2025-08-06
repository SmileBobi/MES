package cn.com.pinai.fm.repository.impl;

import cn.com.pinai.fm.bean.dataobject.UploadFileDO;
import cn.com.pinai.fm.bean.entity.UploadFileEntity;
import cn.com.pinai.fm.converter.UploadFileConverter;
import cn.com.pinai.fm.mapper.UploadFileMapper;
import cn.com.pinai.fm.repository.UploadFileRepository;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

@Repository
public class UploadFileRepositoryImpl extends ServiceImpl<UploadFileMapper, UploadFileDO> implements UploadFileRepository {

    @Resource
    private UploadFileConverter uploadFileConverter;

    @Override
    public boolean save(UploadFileEntity uploadFile) {
        UploadFileDO uploadFileDO = uploadFileConverter.entityToDo(uploadFile);
        return super.save(uploadFileDO);
    }

    @Override
    public UploadFileEntity getByFileAddress(String fileAddress) {
        LambdaQueryWrapper<UploadFileDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(UploadFileDO::getFileAddress, fileAddress);
        return uploadFileConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean updateFileStatus(String fileName, int newStatus, int oldStatus) {
        LambdaUpdateWrapper<UploadFileDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(UploadFileDO::getFileName, fileName);
        updateWrapper.eq(UploadFileDO::getStatus, oldStatus);
        updateWrapper.set(UploadFileDO::getStatus, newStatus);
        return super.update(new UploadFileDO(), updateWrapper);
    }
}
