package cn.com.pinai.fm.service;

import cn.com.pinai.fm.bean.entity.UploadFileEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

public interface UploadFileService {

    UploadFileEntity upload(MultipartFile file);

    UploadFileEntity gaugeUpload(MultipartFile file);

    void gaugeBatchUpload(MultipartFile[] file);

    void acceptanceFileUpload(MultipartFile file, String gaugeCode, String gaugeName, Date acceptTime);

    void engineerFileUpload(MultipartFile file, String gaugeCode, String gaugeName);

    void persistentFile(String fileAddress);

    UploadFileEntity uploadFile(MultipartFile file, String identifying);
}
