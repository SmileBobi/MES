package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CertificateApprovalUserAddReq;
import cn.com.pinai.center.bean.api.req.CertificateApprovalUserEditReq;
import cn.com.pinai.center.bean.api.req.CertificateApprovalUserPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CertificateApprovalUserOutput;
import cn.com.pinai.center.bean.dataobject.CertificateApprovalUserDO;
import cn.com.pinai.center.bean.entity.CertificateApprovalUserEntity;
import cn.com.pinai.center.bean.entity.CertificateApprovalUserQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CertificateApprovalUserConverter extends EntityDoConverter<CertificateApprovalUserEntity, CertificateApprovalUserDO>,
        EntityOutConverter<CertificateApprovalUserEntity, CertificateApprovalUserOutput> {

    CertificateApprovalUserEntity certificateApprovalUserDOAddToEntity(CertificateApprovalUserAddReq certificateApprovalUserAddReq);

    CertificateApprovalUserEntity certificateApprovalUserDOEditToEntity(CertificateApprovalUserEditReq certificateApprovalUserEditReq);

    CertificateApprovalUserQueryEntity certificateApprovalUserDOQueryToEntity(CertificateApprovalUserPageQueryReq certificateApprovalUserPageQueryReq);

}