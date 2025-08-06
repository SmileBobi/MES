package cn.com.pinai.fm.repository;

import cn.com.pinai.fm.bean.entity.UploadFileEntity;

public interface UploadFileRepository {

    boolean save(UploadFileEntity uploadFile);

    UploadFileEntity getByFileAddress(String fileAddress);

    boolean updateFileStatus(String fileName, int newStatus, int oldStatus);

}
