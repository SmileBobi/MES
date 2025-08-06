package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CertificateUploadFileAddReq;
import cn.com.pinai.center.bean.api.req.CertificateUploadFileEditReq;
import cn.com.pinai.center.bean.api.req.CertificateUploadFilePageQueryReq;
import cn.com.pinai.center.bean.api.resp.CertificateUploadFileOutput;
import cn.com.pinai.center.bean.dataobject.CertificateUploadFileDO;
import cn.com.pinai.center.bean.entity.CertificateUploadFileEntity;
import cn.com.pinai.center.bean.entity.CertificateUploadFileQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CertificateUploadFileConverter extends EntityDoConverter<CertificateUploadFileEntity, CertificateUploadFileDO>,
        EntityOutConverter<CertificateUploadFileEntity, CertificateUploadFileOutput> {

    CertificateUploadFileEntity certificateUploadFileDOAddToEntity(CertificateUploadFileAddReq certificateUploadFileAddReq);

    CertificateUploadFileEntity certificateUploadFileDOEditToEntity(CertificateUploadFileEditReq certificateUploadFileEditReq);

    CertificateUploadFileQueryEntity certificateUploadFileDOQueryToEntity(CertificateUploadFilePageQueryReq certificateUploadFilePageQueryReq);

}