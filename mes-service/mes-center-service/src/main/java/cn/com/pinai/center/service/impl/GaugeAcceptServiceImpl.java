package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.constant.MachineTypeResponseCode;
import cn.com.pinai.center.repository.GaugeAcceptRepository;
import cn.com.pinai.center.repository.GaugeRepository;
import cn.com.pinai.center.service.GaugeAcceptService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.GaugeTypeEnum;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.constant.UpkeepEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author junhe
 * @since 2022-04-26 11:35:07
 */
@Service
@Slf4j
public class GaugeAcceptServiceImpl implements GaugeAcceptService {

    @Resource
    private GaugeAcceptRepository gaugeAcceptRepository;

    @Resource
    private GaugeRepository gaugeRepository;


    @Override
    public synchronized void add(GaugeAcceptAddEntity gaugeAcceptAddEntity) {
        GaugeEntity gaugeEntity = gaugeRepository.getEntityByGaugeCode(gaugeAcceptAddEntity.getGaugeCode());
        Assert.notNull(gaugeEntity, GaugeResponseCode.GAUGE_NOT_EXISTED);

        GaugeAcceptEntity gaugeAcceptEntity = new GaugeAcceptEntity();
        GaugeFileDetailsEntity gaugeFileDetailsEntity = gaugeAcceptAddEntity.getFileDetailsEntity();
        gaugeAcceptEntity.setGaugeCode(gaugeAcceptAddEntity.getGaugeCode());
        gaugeAcceptEntity.setGaugeName(gaugeAcceptAddEntity.getGaugeName());
        gaugeAcceptEntity.setAcceptFileName(gaugeFileDetailsEntity.getFileName());
        gaugeAcceptEntity.setAcceptFileAddress(gaugeFileDetailsEntity.getFileAddress());
        gaugeAcceptEntity.setAcceptTime(gaugeAcceptAddEntity.getAcceptTime());
        gaugeAcceptEntity.setCreateUser(TokenHelper.getUserId());
        gaugeAcceptEntity.setCreateTime(new Date());
        gaugeEntity.setAcceptTime(gaugeAcceptAddEntity.getAcceptTime());
        gaugeEntity.setAcceptName(TokenHelper.getUserId());
        gaugeRepository.edit(gaugeEntity);
        gaugeAcceptRepository.add(gaugeAcceptEntity);
    }

    @Override
    public List<GaugeAcceptEntity> getGaugeAcceptByGaugeCode(String gaugeCode){
        return  gaugeAcceptRepository.getGaugeAcceptByGaugeCode(gaugeCode);
    }

    @Override
    public List<GaugeAcceptEntity> getLastGaugeAcceptByGaugeCode(String gaugeCode){
        return  gaugeAcceptRepository.getLastGaugeAcceptByGaugeCode(gaugeCode);
    }

    @Override
    public PageResult<GaugeAcceptEntity> pageQuery(GaugeAcceptQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity) {
        PageResult<GaugeAcceptEntity> pageResult = gaugeAcceptRepository.pageQuery(gaugeQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }
}