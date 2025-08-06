package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.entity.CCDImageDataEntity;
import cn.com.pinai.center.bean.entity.CCDPointDataEntity;
import cn.com.pinai.center.bean.entity.CCDPointDataQueryEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.repository.CCDPointDataRepository;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.service.CCDPointDataService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import io.minio.MinioClient;
import io.minio.RemoveObjectArgs;
import io.minio.errors.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 */
@Service
public class CCDPointDataServiceImpl implements CCDPointDataService {

    @Resource
    private CCDPointDataRepository pointDataRepository;
    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;
    @Resource
    private UserFeign userFeign;

    @Resource(name = "minioClient24")
    private MinioClient minioClient24;

    @Override
    public boolean replaceImg(CCDPointDataEntity pointDataEntity) {
        // 查询CCD最新的一条数据
        MaterialProduceReportEntity entity = materialProduceReportRepository.getLatestCCDRecord(pointDataEntity.getMaterialProductionCode());
        Assert.notNull(entity, ReportResponseCode.REPORT_DATA_NOT_EXISTS);
        boolean isOk = true;
        if (StringUtils.isNotBlank(entity.getExtraInfo())) {
            List<CCDImageDataEntity> entities = JSON.parseArray(entity.getExtraInfo(), CCDImageDataEntity.class);
            for (CCDImageDataEntity imageData : entities) {
                if (imageData.getSerialNum().equals(pointDataEntity.getPointId())) {
                    pointDataEntity.setReplaceBeforeUrl(imageData.getFileAddress());

                    //删除minio旧图片
                    try {
                        String oldObjectName = imageData.getFileAddress().replace("file/","");
                        String bucketName = "file";
                        RemoveObjectArgs removeObjectArgs  = RemoveObjectArgs.builder()
                                .bucket(bucketName).object(oldObjectName).build();
                        minioClient24.removeObject(removeObjectArgs);
                    }catch (ErrorResponseException | InsufficientDataException | InternalException |
                            InvalidKeyException
                            | InvalidResponseException | IOException | NoSuchAlgorithmException |
                            ServerException | XmlParserException e) {
                        e.printStackTrace();
                    }

                    // 替换新的图片地址
                    imageData.setFileAddress(pointDataEntity.getReplaceAfterUrl());
                    imageData.setResult(pointDataEntity.getResult());
                }
                if (OkNgEnum.NG.getCode().equals(imageData.getResult())) {
                    isOk = false;
                }
            }
            entity.setExtraInfo(JSON.toJSONString(entities));
        }
        // 判断所有点位是否全是OK，则将主记录的结果改为OK
        if (Boolean.TRUE.equals(isOk)) {
            entity.setResult(OkNgEnum.OK.getCode());
            entity.setErrorCode(null);
        }
        materialProduceReportRepository.updateCCDPoint(entity);
        pointDataEntity.setOrderId(entity.getOrderId());
        pointDataEntity.setMaterialCode(entity.getMaterialCode());
        return pointDataRepository.add(pointDataEntity);
    }

    @Override
    public PageResult<CCDPointDataEntity> pageQuery(CCDPointDataQueryEntity pointDataQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(pointDataQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), pointDataQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                pointDataQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<CCDPointDataEntity> pageResult = pointDataRepository.pageQuery(pointDataQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<Integer> getLatestCCDRecord(String materialProductionCode) {
        List<Integer> serialNums = null;
        // 查询CCD最新的一条数据
        MaterialProduceReportEntity entity = materialProduceReportRepository.getLatestCCDRecord(materialProductionCode);
        Assert.notNull(entity, ReportResponseCode.REPORT_DATA_NOT_EXISTS);
        if (StringUtils.isNotBlank(entity.getExtraInfo())) {
            serialNums = JSON.parseArray(entity.getExtraInfo(), CCDImageDataEntity.class).stream().filter(x -> OkNgEnum.NG.getCode().equals(x.getResult())).map(CCDImageDataEntity::getSerialNum).collect(Collectors.toList());
        }
        return serialNums;
    }
}