package cn.com.pinai.fm.repository.impl;

import cn.com.pinai.fm.bean.dataobject.UploadEngineerFileDO;
import cn.com.pinai.fm.bean.entity.UploadEngineerFileEntity;
import cn.com.pinai.fm.converter.UploadEngineerFileConverter;
import cn.com.pinai.fm.mapper.UploadEngineerFileMapper;
import cn.com.pinai.fm.repository.UploadEngineerFileRepository;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

@Repository
public class UploadEngineerFileRepositoryImpl extends ServiceImpl<UploadEngineerFileMapper, UploadEngineerFileDO> implements UploadEngineerFileRepository {

    @Resource
    private UploadEngineerFileConverter uploadEngineerFileConverter;

    @Override
    public boolean save(UploadEngineerFileEntity uploadEngineerFileEntity) {
        UploadEngineerFileDO uploadEngineerFileDO = uploadEngineerFileConverter.entityToDo(uploadEngineerFileEntity);
        return super.save(uploadEngineerFileDO);
    }


}
