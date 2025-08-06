package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeFileDetailsEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordQueryEntity;
import cn.com.pinai.center.repository.GaugeMaintenanceItemsRepository;
import cn.com.pinai.center.repository.GaugeMaintenanceRecordRepository;
import cn.com.pinai.center.service.GaugeMaintenanceRecordService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.FileHelper;
import cn.com.pinai.core.helper.UuidHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.minio.helper.MinioUtil;
import cn.com.pinai.service.minio.prop.MinioProperties;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Slf4j
@Service
public class GaugeMaintenanceRecordServiceImpl implements GaugeMaintenanceRecordService {

    @Resource
    private GaugeMaintenanceRecordRepository gaugeMaintenanceRecordRepository;
    @Resource
    private GaugeMaintenanceItemsRepository gaugeMaintenanceItemsRepository;
    @Resource
    private MinioProperties minioProperties;
    @Resource
    private UserFeign userFeign;
    @Resource
    private MinioUtil minioUtil;

    @Override
    public boolean add(GaugeMaintenanceRecordEntity gaugeMaintenanceRecordEntity, List<Integer> contentIds) {
        StringBuffer content = new StringBuffer();
        contentIds.forEach(id -> {
            content.append(gaugeMaintenanceItemsRepository.getOneById(id).getContent() + ",");
        });
        gaugeMaintenanceRecordEntity.setContent(content.toString().substring(0, content.toString().length() - 1));
        return gaugeMaintenanceRecordRepository.add(gaugeMaintenanceRecordEntity);
    }

    @Override
    public boolean edit(GaugeMaintenanceRecordEntity recordEntity) {
        return gaugeMaintenanceRecordRepository.edit(recordEntity);
    }

    @Override
    public PageResult<GaugeMaintenanceRecordEntity> pageQuery(GaugeMaintenanceRecordQueryEntity gaugeMaintenanceRecordQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(gaugeMaintenanceRecordQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), gaugeMaintenanceRecordQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                gaugeMaintenanceRecordQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<GaugeMaintenanceRecordEntity> pageResult = gaugeMaintenanceRecordRepository.pageQuery(gaugeMaintenanceRecordQueryEntity, pageQueryEntity);
        for (GaugeMaintenanceRecordEntity data : pageResult.getData()) {
            List<GaugeFileDetailsEntity> fileList = data.getRelatedFile().getFileList();
            for (GaugeFileDetailsEntity gaugeFileDetailsEntity : fileList) {
                if ("委托申请单".equals(gaugeFileDetailsEntity.getFileType())){
                    data.setEntrustFileUrl(gaugeFileDetailsEntity.getFileAddress());
                }
                if ("首检报告".equals(gaugeFileDetailsEntity.getFileType())){
                    data.setFirstInspectionFileUrl(gaugeFileDetailsEntity.getFileAddress());
                }
            }
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public GaugeMaintenanceRecordEntity getOneByCodeAndStatus(String gaugeCode) {
        return gaugeMaintenanceRecordRepository.getOneByCodeAndStatus(gaugeCode);
    }

    @Override
    public GaugeFileDetailsEntity uploadFile(String fileType, MultipartFile file) {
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

        GaugeFileDetailsEntity fileDetailsEntity = new GaugeFileDetailsEntity();
        fileDetailsEntity.setFileType(fileType);
        fileDetailsEntity.setFileName(fileName);
        fileDetailsEntity.setFileAddress(fileAddress);

        return fileDetailsEntity;
    }
}