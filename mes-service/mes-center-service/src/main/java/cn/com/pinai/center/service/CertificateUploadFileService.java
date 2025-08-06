package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.CertificateUploadFileDelReq;
import cn.com.pinai.center.bean.api.req.CertificateUploadFileReq;
import cn.com.pinai.center.bean.entity.CertificateUploadFileEntity;
import cn.com.pinai.center.bean.entity.CertificateUploadFileQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
* <p>
* 证书上传文件表 服务类
* </p>
*
* @author pinai
* @since 2024-01-17 15:21:24
*/
public interface CertificateUploadFileService  {
    void add(CertificateUploadFileEntity certificateUploadFileEntity);

    void edit(CertificateUploadFileEntity certificateUploadFileEntity);

    PageResult<CertificateUploadFileEntity> pageQuery(CertificateUploadFileQueryEntity certificateUploadFileQueryEntity, PageQueryEntity
            pageQueryEntity);

    void certificateUploadFile(MultipartFile[] files, String materialCode, String materialName);

    Boolean delete(CertificateUploadFileDelReq certificateUploadFileDelReq);

    List<CertificateUploadFileEntity> queryListByCertificateId(String certificateId);

    void certificateUploadFile(CertificateUploadFileReq certificateUploadFileReq);
}
