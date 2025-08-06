package cn.com.pinai.fm.repository;

import cn.com.pinai.fm.bean.entity.UploadFileEntity;
import cn.com.pinai.fm.bean.entity.UploadGaugeFileEntity;

import java.util.List;

public interface UploadGaugeFileRepository {
    boolean saveBatchGaugeSheet(List<UploadGaugeFileEntity> uploadGaugeFileEntities);

}
