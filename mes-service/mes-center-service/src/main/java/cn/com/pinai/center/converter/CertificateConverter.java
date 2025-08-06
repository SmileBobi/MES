package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CertificateAddReq;
import cn.com.pinai.center.bean.api.req.CertificateEditReq;
import cn.com.pinai.center.bean.api.req.CertificatePageQueryReq;
import cn.com.pinai.center.bean.api.resp.CertificateOutput;
import cn.com.pinai.center.bean.dataobject.CertificateDO;
import cn.com.pinai.center.bean.entity.CertificateEntity;
import cn.com.pinai.center.bean.entity.CertificateQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CertificateConverter extends EntityDoConverter<CertificateEntity, CertificateDO>,
        EntityOutConverter<CertificateEntity, CertificateOutput> {

    CertificateEntity certificateDOAddToEntity(CertificateAddReq certificateAddReq);

    CertificateEntity certificateDOEditToEntity(CertificateEditReq certificateEditReq);

    CertificateQueryEntity certificateDOQueryToEntity(CertificatePageQueryReq certificatePageQueryReq);

}