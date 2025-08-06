package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.resp.GaugeUseOutput;
import cn.com.pinai.center.bean.dataobject.GaugeReviewDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.repository.GaugeMaintenanceRecordRepository;
import cn.com.pinai.center.repository.GaugeRepository;
import cn.com.pinai.center.repository.GaugeReviewRepository;
import cn.com.pinai.center.repository.GaugeUpkeepRepository;
import cn.com.pinai.center.service.GaugeReviewService;
import cn.com.pinai.center.service.GaugeService;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.*;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.batch.BatchHandler;
import cn.com.pinai.service.batch.BatchTypeAnnotation;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.minio.helper.MinioUtil;
import cn.com.pinai.service.minio.prop.MinioProperties;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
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
@Service
@Slf4j
public class GaugeReviewServiceImpl implements GaugeReviewService {

    @Resource
    private GaugeReviewRepository gaugeReviewRepository;

    @Resource
    private GaugeRepository gaugeRepository;


    @Override
    public  void review(GaugeReviewEntity gaugeReviewEntity) {
        //根据治具编码查询查寻该治具所有审核
        String gaugeCode = gaugeReviewEntity.getGaugeCode();
        List<GaugeReviewEntity> gaugeReviewEntities = new ArrayList<GaugeReviewEntity>();
        gaugeReviewEntities = gaugeReviewRepository.getGaugeReviewsByGaugeCode(gaugeCode);
        //遍历该治具所有审核，查重
        for (GaugeReviewEntity entity: gaugeReviewEntities) {
            if(entity.getReviewType()==1&&entity.getReviewStatus()==1){
                Assert.isFalse(entity.getReviewType().equals(gaugeReviewEntity.getReviewType()),GaugeResponseCode.GAUGE_PRODUCTION_REVIEW_EXISTED,gaugeReviewEntity.getGaugeCode());
            }else if(entity.getReviewType()==2&&entity.getReviewStatus()==1){
                Assert.isFalse(entity.getReviewType().equals(gaugeReviewEntity.getReviewType()),GaugeResponseCode.GAUGE_QUALITY_REVIEW_EXISTED,gaugeReviewEntity.getGaugeCode());
            }else if(entity.getReviewType()==3&&entity.getReviewStatus()==1){
                Assert.isFalse(entity.getReviewType().equals(gaugeReviewEntity.getReviewType()),GaugeResponseCode.GAUGE_ENGINEERING_REVIEW_EXISTED,gaugeReviewEntity.getGaugeCode());
            }

        }
        //治具三方审核
        gaugeReviewRepository.review(gaugeReviewEntity);
        //判断三方审核条数，如果已经有两条记录，第三条记录审核完成，治具主表状态改为已审核
        if(gaugeReviewEntities.size()==2){
            gaugeRepository.updateStatus(gaugeCode,1);
        }

    }

    @Override
    public List<GaugeReviewEntity> getGaugeReviewsByGaugeCode(String gaugeCode){
        List<GaugeReviewEntity> pageResult = gaugeReviewRepository.getGaugeReviewsByGaugeCode(gaugeCode);
        InjectRelation.inject(pageResult);
        return  pageResult;

    }


}