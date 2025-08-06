package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.CertificateUploadFileDelReq;
import cn.com.pinai.center.bean.api.req.CertificateUploadFileReq;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.UploadFileIdentifier;
import cn.com.pinai.center.repository.CertificateRepository;
import cn.com.pinai.center.repository.CertificateUploadFileRepository;
import cn.com.pinai.center.service.CertificateUploadFileService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.BatchHandleResponseCode;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.FileHelper;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.core.helper.UuidHelper;
import cn.com.pinai.service.minio.helper.MinioUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* 证书上传文件表 服务实现类
* </p>
*
* @author pinai
* @since 2024-01-17 15:21:24
*/
@Service
@Slf4j
public class CertificateUploadFileServiceImpl implements CertificateUploadFileService {
    @Resource
    private MinioUtil minioUtil;
    @Resource
    private CertificateUploadFileRepository certificateUploadFileRepository;
    @Resource
    private CertificateRepository certificateRepository;

    @Override
    public void add(CertificateUploadFileEntity certificateUploadFileEntity) {
        // TODO:校验重复、生成序列号
        certificateUploadFileRepository.add(certificateUploadFileEntity);
    }

    @Override
    public void edit(CertificateUploadFileEntity certificateUploadFileEntity) {
        certificateUploadFileRepository.edit(certificateUploadFileEntity);
    }

    @Override
    public PageResult<CertificateUploadFileEntity> pageQuery(CertificateUploadFileQueryEntity certificateUploadFileQueryEntity, PageQueryEntity
    pageQueryEntity) {
        return certificateUploadFileRepository.pageQuery(certificateUploadFileQueryEntity, pageQueryEntity);
    }

    @Override
    @Transactional
    public void certificateUploadFile(MultipartFile[] files,String materialCode, String materialName) {
        Integer certificateId = null;
        CertificateEntity entity = certificateRepository.getByCode(materialCode);
        if(entity == null){
            //创建证书
            CertificateEntity certificateEntity = new CertificateEntity();
            certificateEntity.setCode(materialCode);
            certificateEntity.setName(materialName);
            certificateEntity.setBillState(2);
            certificateEntity.setWorkBillState(2);
            certificateEntity.setQaBillState(2);
            certificateEntity.setFileNum(files.length);
            certificateId = certificateRepository.add(certificateEntity);
        }else{
            certificateId = entity.getId();
            certificateRepository.editFileNum(certificateId,entity.getFileNum()+1);
        }


        for (MultipartFile file: files){
            // 获取文件后缀
            String suffix = FileHelper.getSuffix(file);
            // 新生成的文件名
            String fileName = UuidHelper.getSimpleUuid() + StrUtil.DOT + suffix;
            try {
                String s = minioUtil.uploadFile(fileName, file);
            } catch (Exception e) {
                log.error("上传文件异常", e);
                throw new BusinessException(CommonResponseCode.UPLOAD_FAILURE);
            }
            // 创建任务
            CertificateUploadFileEntity certificateUploadFileEntity = new CertificateUploadFileEntity();
            certificateUploadFileEntity.setCertificateId(certificateId);
            certificateUploadFileEntity.setOriginalFileName(file.getOriginalFilename());
            certificateUploadFileEntity.setFileName(fileName);
            certificateUploadFileEntity.setFileAddress("file/" + fileName);
            certificateUploadFileEntity.setCreateUser(TokenHelper.getUserId());
            certificateUploadFileEntity.setStatus(2);
            certificateUploadFileRepository.add(certificateUploadFileEntity);
        }
    }

    @Override
    public void certificateUploadFile(CertificateUploadFileReq certificateUploadFileReq) {
        Integer certificateId = null;
        CertificateEntity entity = certificateRepository.getByCode(certificateUploadFileReq.getMaterialCode());

        List<UploadFileEntity> fileAddressList = certificateUploadFileReq.getFileAddress();
        if(entity == null){
            //创建证书
            CertificateEntity certificateEntity = new CertificateEntity();
            certificateEntity.setCode(certificateUploadFileReq.getMaterialCode());
            certificateEntity.setName(certificateUploadFileReq.getMaterialName());
            certificateEntity.setBillState(2);
            certificateEntity.setWorkBillState(2);
            certificateEntity.setQaBillState(2);
            certificateEntity.setFileNum(certificateUploadFileReq.getFileAddress().size());
            certificateId = certificateRepository.add(certificateEntity);
        }else{
            certificateId = entity.getId();
            Assert.isFalse(entity.getBillState().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.UPLOAD_REVIEW_SUCCESS, certificateUploadFileReq.getMaterialCode());
            certificateRepository.editFileNum(certificateId,entity.getFileNum()+fileAddressList.size());
        }

        for (UploadFileEntity uploadFileEntity: fileAddressList){
            // 创建任务
            CertificateUploadFileEntity certificateUploadFileEntity = new CertificateUploadFileEntity();
            certificateUploadFileEntity.setCertificateId(certificateId);
            certificateUploadFileEntity.setOriginalFileName(uploadFileEntity.getOriginalFileName());
            certificateUploadFileEntity.setFileName(uploadFileEntity.getFileName());
            certificateUploadFileEntity.setFileAddress(uploadFileEntity.getFileAddress());
            certificateUploadFileEntity.setCreateUser(TokenHelper.getUserId());
            certificateUploadFileEntity.setStatus(2);
            certificateUploadFileRepository.add(certificateUploadFileEntity);
        }
    }

    @Override
    public Boolean delete(CertificateUploadFileDelReq certificateUploadFileDelReq) {
        CertificateUploadFileEntity certificateUploadFileEntity = certificateUploadFileRepository.getById(certificateUploadFileDelReq.getId());
        CertificateEntity entity = certificateRepository.getById(certificateUploadFileEntity.getCertificateId());
        certificateRepository.editFileNum(certificateUploadFileDelReq.getId(),entity.getFileNum()-1);
        certificateUploadFileRepository.delById(certificateUploadFileDelReq.getId());
        return true;
    }

    @Override
    public List<CertificateUploadFileEntity> queryListByCertificateId(String certificateId) {
        return certificateUploadFileRepository.queryListByCertificateId(certificateId);
    }
}