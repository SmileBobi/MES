package cn.com.pinai.fm.repository.impl;

import cn.com.pinai.fm.bean.dataobject.UploadFileDO;
import cn.com.pinai.fm.bean.dataobject.UploadGaugeFileDO;
import cn.com.pinai.fm.bean.entity.UploadFileEntity;
import cn.com.pinai.fm.bean.entity.UploadGaugeFileEntity;
import cn.com.pinai.fm.converter.UploadFileConverter;
import cn.com.pinai.fm.converter.UploadGaugeFileConverter;
import cn.com.pinai.fm.mapper.UploadFileMapper;
import cn.com.pinai.fm.mapper.UploadGaugeFileMapper;
import cn.com.pinai.fm.repository.UploadFileRepository;
import cn.com.pinai.fm.repository.UploadGaugeFileRepository;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class UploadGaugeFileRepositoryImpl extends ServiceImpl<UploadGaugeFileMapper, UploadGaugeFileDO> implements UploadGaugeFileRepository {

    @Resource
    private UploadFileConverter uploadFileConverter;

    @Resource
    private UploadGaugeFileConverter uploadGaugeFileConverter;


    @Override
    public boolean saveBatchGaugeSheet(List<UploadGaugeFileEntity> uploadGaugeFileEntities) {
        return super.saveBatch(uploadGaugeFileConverter.entitiesToDos(uploadGaugeFileEntities));
    }

}
