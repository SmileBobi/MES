package cn.com.pinai.fm.service.impl;

import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.fm.bean.entity.UploadAcceptFileEntity;
import cn.com.pinai.fm.bean.entity.UploadEngineerFileEntity;
import cn.com.pinai.fm.bean.entity.UploadFileEntity;
import cn.com.pinai.fm.bean.entity.UploadGaugeFileEntity;
import cn.com.pinai.fm.constant.FmResponseCode;
import cn.com.pinai.fm.constant.UploadFileStatusEnum;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.FileHelper;
import cn.com.pinai.core.helper.UuidHelper;
import cn.com.pinai.fm.repository.UploadAcceptFileRepository;
import cn.com.pinai.fm.repository.UploadEngineerFileRepository;
import cn.com.pinai.fm.repository.UploadFileRepository;
import cn.com.pinai.fm.repository.UploadGaugeFileRepository;
import cn.com.pinai.fm.service.UploadFileService;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.minio.helper.MinioUtil;
import cn.com.pinai.service.minio.prop.MinioProperties;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class UploadFileServiceImpl implements UploadFileService {

    @Resource
    private MinioUtil minioUtil;
    @Resource
    private MinioProperties minioProperties;
    @Resource
    private UploadFileRepository uploadFileRepository;

    @Resource
    private UploadAcceptFileRepository uploadAcceptFileRepository;

    @Resource
    private UploadGaugeFileRepository uploadGaugeFileRepository;

    @Resource
    private UploadEngineerFileRepository uploadEngineerFileRepository;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public UploadFileEntity upload(MultipartFile file) {
        String suffix = FileHelper.getSuffix(file);
        String fileName = UuidHelper.getSimpleUuid() + StrUtil.DOT + suffix;
        String bucket = minioProperties.getBucket();

        String fileAddress = bucket + StrUtil.SLASH + fileName;

        try {
            minioUtil.uploadFile(fileName, file);
        } catch (Exception e) {
            log.error("上传文件异常", e);
            throw new BusinessException(CommonResponseCode.UPLOAD_FAILURE);
        }

        UploadFileEntity uploadFileEntity = new UploadFileEntity();
        uploadFileEntity.setFileName(fileName);
        uploadFileEntity.setFileAddress(fileAddress);
        uploadFileEntity.setOriginalFileName(file.getOriginalFilename());
        uploadFileEntity.setStatus(UploadFileStatusEnum.TEMPORARY.getStatus());
        uploadFileRepository.save(uploadFileEntity);
        return uploadFileEntity;
    }

    @Override
    public UploadFileEntity uploadFile(MultipartFile file, String identifying) {
        String fileName = FileHelper.getNameExcludeSuffix(file.getOriginalFilename()) + StrUtil.DOT + FileHelper.getSuffix(file);
        String fileAddress = minioProperties.getEndpoint() + StrUtil.SLASH + minioProperties.getBucket() + StrUtil.SLASH + fileName;

        try {
            minioUtil.uploadFile(fileName, file);
        } catch (Exception e) {
            log.error("上传文件异常", e);
            throw new BusinessException(CommonResponseCode.UPLOAD_FAILURE);
        }

        UploadFileEntity uploadFileEntity = new UploadFileEntity();
        uploadFileEntity.setFileName("(" + identifying + ")" + fileName);
        uploadFileEntity.setFileAddress(fileAddress);
        uploadFileEntity.setOriginalFileName(file.getOriginalFilename());
        uploadFileEntity.setStatus(UploadFileStatusEnum.PERMANENT.getStatus());
        uploadFileRepository.save(uploadFileEntity);
        return uploadFileEntity;
    }

    @Override
    public UploadFileEntity gaugeUpload(MultipartFile file) {
        String fileName = file.getOriginalFilename();
        String endpoint = minioProperties.getEndpoint();
        String bucket = minioProperties.getBucket();

        String fileAddress = endpoint + StrUtil.SLASH + bucket + StrUtil.SLASH + fileName;

        try {
            minioUtil.uploadFile(fileName, file);
        } catch (Exception e) {
            log.error("上传文件异常", e);
            throw new BusinessException(CommonResponseCode.UPLOAD_FAILURE);
        }

        UploadFileEntity uploadFileEntity = new UploadFileEntity();
        uploadFileEntity.setFileName(fileName);
        uploadFileEntity.setFileAddress(fileAddress);
        uploadFileEntity.setOriginalFileName(file.getOriginalFilename());
        uploadFileEntity.setStatus(UploadFileStatusEnum.TEMPORARY.getStatus());
        return uploadFileEntity;
    }

    @Override
    public void gaugeBatchUpload(MultipartFile[] file) {
        List<UploadGaugeFileEntity> uploadGaugeFileEntities = new ArrayList<UploadGaugeFileEntity>();
        try {
            for (MultipartFile multipartFile : file) {
                UploadGaugeFileEntity uploadGaugeFileEntity = new UploadGaugeFileEntity();
                System.out.println(multipartFile.getOriginalFilename());
                String fileName = multipartFile.getOriginalFilename();
                System.out.println(fileName);
                String endpoint = minioProperties.getEndpoint();
                String bucket = minioProperties.getBucket();
                String sheetCode = "TZ" + idGenerator.generateGaugeSheetCode();
                String fileAddress = endpoint + StrUtil.SLASH + bucket + StrUtil.SLASH + fileName;
                uploadGaugeFileEntity.setSheetCode(sheetCode);
                uploadGaugeFileEntity.setSheetName(fileName);
                uploadGaugeFileEntity.setCreateUser(TokenHelper.getUserId());
                uploadGaugeFileEntity.setCreateTime(new Date());
                uploadGaugeFileEntity.setSheetFileAddress(fileAddress);
                minioUtil.uploadFile(fileName, multipartFile);
                uploadGaugeFileEntities.add(uploadGaugeFileEntity);
            }
        } catch (Exception e) {
            log.error("上传文件异常", e);
            throw new BusinessException(CommonResponseCode.UPLOAD_FAILURE);
        }
        uploadGaugeFileRepository.saveBatchGaugeSheet(uploadGaugeFileEntities);
    }

    @Override
    public void acceptanceFileUpload(MultipartFile file, String gaugeCode, String gaugeName, Date acceptTime) {
        String fileName = file.getOriginalFilename();
        String endpoint = minioProperties.getEndpoint();
        String bucket = minioProperties.getBucket();
        String fileAddress = endpoint + StrUtil.SLASH + bucket + StrUtil.SLASH + fileName;

        try {
            minioUtil.uploadFile(fileName, file);
        } catch (Exception e) {
            log.error("上传文件异常", e);
            throw new BusinessException(CommonResponseCode.UPLOAD_FAILURE);
        }
        UploadAcceptFileEntity uploadAcceptFileEntity = new UploadAcceptFileEntity();
        uploadAcceptFileEntity.setGaugeCode(gaugeCode);
        uploadAcceptFileEntity.setGaugeName(gaugeName);
        uploadAcceptFileEntity.setAcceptFileName(fileName);
        uploadAcceptFileEntity.setAcceptFileAddress(fileAddress);
        uploadAcceptFileEntity.setOriginalFileName(file.getOriginalFilename());
        uploadAcceptFileEntity.setAcceptTime(acceptTime);
        uploadAcceptFileEntity.setCreateTime(new Date());
        uploadAcceptFileEntity.setCreateUser(TokenHelper.getUserId());
        uploadAcceptFileRepository.save(uploadAcceptFileEntity);
    }

    @Override
    public void engineerFileUpload(MultipartFile file, String gaugeCode, String gaugeName) {
        String fileName = file.getOriginalFilename();
        String endpoint = minioProperties.getEndpoint();
        String bucket = minioProperties.getBucket();
        String fileAddress = endpoint + StrUtil.SLASH + bucket + StrUtil.SLASH + fileName;

        try {
            minioUtil.uploadFile(fileName, file);
        } catch (Exception e) {
            log.error("上传文件异常", e);
            throw new BusinessException(CommonResponseCode.UPLOAD_FAILURE);
        }
        UploadEngineerFileEntity uploadEngineerFileEntity = new UploadEngineerFileEntity();
        uploadEngineerFileEntity.setGaugeCode(gaugeCode);
        uploadEngineerFileEntity.setGaugeName(gaugeName);
        uploadEngineerFileEntity.setEngineerFileName(fileName);
        uploadEngineerFileEntity.setEngineerFileAddress(fileAddress);
        uploadEngineerFileEntity.setOriginalFileName(file.getOriginalFilename());
        uploadEngineerFileEntity.setCreateTime(new Date());
        uploadEngineerFileEntity.setCreateUser(TokenHelper.getUserId());
        uploadEngineerFileRepository.save(uploadEngineerFileEntity);
    }

    @Override
    public void persistentFile(String fileAddress) {
        UploadFileEntity uploadFileEntity = uploadFileRepository.getByFileAddress(fileAddress);
        Assert.notNull(uploadFileEntity, FmResponseCode.FILE_NOT_EXISTS, fileAddress);
        uploadFileRepository.updateFileStatus(uploadFileEntity.getFileName(),
                UploadFileStatusEnum.PERMANENT.getStatus(), uploadFileEntity.getStatus());
    }
}
