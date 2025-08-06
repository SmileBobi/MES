package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeEngineerEntity;
import cn.com.pinai.center.bean.entity.GaugeEngineerQueryEntity;
import cn.com.pinai.center.repository.GaugeEngineerRepository;
import cn.com.pinai.center.service.GaugeEngineerService;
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
public class GaugeEngineerServiceImpl implements GaugeEngineerService {

    @Resource
    private GaugeEngineerRepository gaugeEngineerRepository;

    @Override
    public List<GaugeEngineerEntity> getGaugeEngineerByGaugeCode(String gaugeCode){
        return  gaugeEngineerRepository.getGaugeEngineerByGaugeCode(gaugeCode);
    }

    @Override
    public List<GaugeEngineerEntity> getLastGaugeEngineerByGaugeCode(String gaugeCode){
        return  gaugeEngineerRepository.getLastGaugeEngineerByGaugeCode(gaugeCode);
    }

    @Override
    public PageResult<GaugeEngineerEntity> pageQuery(GaugeEngineerQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity) {
        PageResult<GaugeEngineerEntity> pageResult = gaugeEngineerRepository.pageQuery(gaugeQueryEntity, pageQueryEntity);
        List<GaugeEngineerEntity> data = pageResult.getData();
        InjectRelation.inject(pageResult);
        return pageResult;
    }

}