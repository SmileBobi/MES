package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.CertificateEntity;
import cn.com.pinai.center.bean.entity.CertificateQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 物料表 数据操作层
* </p>
*
* @author pinai
* @since 2024-01-17 15:21:09
*/
public interface CertificateRepository {

    Integer add(CertificateEntity certificateEntity);

    boolean edit(CertificateEntity certificateEntity);

    PageResult<CertificateEntity> pageQuery(CertificateQueryEntity certificateQueryEntity, PageQueryEntity pageQueryEntity);

    List<CertificateEntity> list(CertificateQueryEntity certificateQueryEntity);

    CertificateEntity getByCode(String materialCode);

    boolean editWorkBillState(Integer id,Integer billState);

    boolean editQaBillState(Integer id,Integer billState);

    boolean editBillState(Integer id,Integer billState);

    boolean editFileNum(Integer id,int fileNum);

    CertificateEntity getById(Integer id);
}