package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.CertificateEntity;
import cn.com.pinai.center.bean.entity.CertificateQueryEntity;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
* <p>
* 物料表 服务类
* </p>
*
* @author pinai
* @since 2024-01-17 15:21:09
*/
public interface CertificateService  {
    void add(CertificateEntity certificateEntity);

    void edit(CertificateEntity certificateEntity);

    PageResult<CertificateEntity> pageQuery(CertificateQueryEntity certificateQueryEntity, PageQueryEntity
            pageQueryEntity);

    CertificateEntity detail(String materialCode);
}
