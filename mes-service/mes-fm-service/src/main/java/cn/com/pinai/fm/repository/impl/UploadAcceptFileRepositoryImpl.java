package cn.com.pinai.fm.repository.impl;

import cn.com.pinai.fm.bean.dataobject.UploadAcceptFileDO;
import cn.com.pinai.fm.bean.dataobject.UploadFileDO;
import cn.com.pinai.fm.bean.entity.UploadAcceptFileEntity;
import cn.com.pinai.fm.bean.entity.UploadFileEntity;
import cn.com.pinai.fm.converter.UploadAcceptFileConverter;
import cn.com.pinai.fm.mapper.UploadAcceptFileMapper;
import cn.com.pinai.fm.mapper.UploadFileMapper;
import cn.com.pinai.fm.repository.UploadAcceptFileRepository;
import cn.com.pinai.fm.repository.UploadFileRepository;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

@Repository
public class UploadAcceptFileRepositoryImpl extends ServiceImpl<UploadAcceptFileMapper, UploadAcceptFileDO> implements UploadAcceptFileRepository {

    @Resource
    private UploadAcceptFileConverter uploadAcceptFileConverter;

    @Override
    public boolean save(UploadAcceptFileEntity uploadAcceptanceFileEntity) {
        UploadAcceptFileDO uploadAcceptFileDO = uploadAcceptFileConverter.entityToDo(uploadAcceptanceFileEntity);
        return super.save(uploadAcceptFileDO);
    }


}
