package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.CertificateApprovalUserEntity;
import cn.com.pinai.center.bean.entity.CertificateApprovalUserQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 证书审批人表 数据操作层
* </p>
*
* @author pinai
* @since 2024-01-15 14:27:17
*/
public interface CertificateApprovalUserRepository {

    boolean add(CertificateApprovalUserEntity certificateApprovalUserEntity);

    boolean edit(CertificateApprovalUserEntity certificateApprovalUserEntity);

    PageResult<CertificateApprovalUserEntity> pageQuery(CertificateApprovalUserQueryEntity certificateApprovalUserQueryEntity, PageQueryEntity pageQueryEntity);

    List<CertificateApprovalUserEntity> list(CertificateApprovalUserQueryEntity certificateApprovalUserQueryEntity);

    CertificateApprovalUserEntity getByPhone(String phone);

    boolean delete(String id);

    CertificateApprovalUserEntity getByUserId(String userId);
}