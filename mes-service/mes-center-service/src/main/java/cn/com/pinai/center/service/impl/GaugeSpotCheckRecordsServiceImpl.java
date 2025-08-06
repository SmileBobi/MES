package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeSpotCheckRecordsEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckQueryEntity;
import cn.com.pinai.center.repository.GaugeSpotCheckRecordsRepository;
import cn.com.pinai.center.service.GaugeSpotCheckRecordsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.relation.InjectRelation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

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
public class GaugeSpotCheckRecordsServiceImpl implements GaugeSpotCheckRecordsService {

    @Resource
    private GaugeSpotCheckRecordsRepository gaugeSpotCheckRecordsRepository;

    @Override
    public PageResult<GaugeSpotCheckRecordsEntity> pageQuery(GaugeSpotCheckQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity) {
        PageResult<GaugeSpotCheckRecordsEntity> pageResult = gaugeSpotCheckRecordsRepository.pageQuery(gaugeQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

}