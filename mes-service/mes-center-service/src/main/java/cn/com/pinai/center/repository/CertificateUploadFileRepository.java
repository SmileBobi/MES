package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.CertificateUploadFileEntity;
import cn.com.pinai.center.bean.entity.CertificateUploadFileQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 证书上传文件表 数据操作层
* </p>
*
* @author pinai
* @since 2024-01-17 15:21:24
*/
public interface CertificateUploadFileRepository {

    boolean add(CertificateUploadFileEntity certificateUploadFileEntity);

    boolean edit(CertificateUploadFileEntity certificateUploadFileEntity);

    PageResult<CertificateUploadFileEntity> pageQuery(CertificateUploadFileQueryEntity certificateUploadFileQueryEntity, PageQueryEntity pageQueryEntity);

    List<CertificateUploadFileEntity> list(CertificateUploadFileQueryEntity certificateUploadFileQueryEntity);

    boolean delById(Integer id);

    List<CertificateUploadFileEntity> queryListByCertificateId(String certificateId);

    CertificateUploadFileEntity getById(Integer id);
}