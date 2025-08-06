package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.CertificateApprovalUserEntity;
import cn.com.pinai.center.bean.entity.CertificateApprovalUserQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
* <p>
* 证书审批人表 服务类
* </p>
*
* @author pinai
* @since 2024-01-15 14:27:17
*/
public interface CertificateApprovalUserService {
    void add(CertificateApprovalUserEntity certificateApprovalUserEntity);

    void edit(CertificateApprovalUserEntity certificateApprovalUserEntity);

    PageResult<CertificateApprovalUserEntity> pageQuery(CertificateApprovalUserQueryEntity certificateApprovalUserQueryEntity, PageQueryEntity
            pageQueryEntity);

    void delete(String id);
}
