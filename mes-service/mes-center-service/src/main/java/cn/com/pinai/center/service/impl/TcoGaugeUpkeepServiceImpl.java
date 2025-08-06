package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepQueryEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepQueryEntity;
import cn.com.pinai.center.repository.GaugeUpkeepRepository;
import cn.com.pinai.center.repository.TcoGaugeUpkeepRepository;
import cn.com.pinai.center.service.GaugeUpkeepService;
import cn.com.pinai.center.service.TcoGaugeUpkeepService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.relation.InjectRelation;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2022-04-27 15:17:08
 */
@Service
public class TcoGaugeUpkeepServiceImpl implements TcoGaugeUpkeepService {

    @Resource
    private TcoGaugeUpkeepRepository tcoGaugeUpkeepRepository;

    @Override
    public void add(TcoGaugeUpkeepEntity gaugeUpkeepEntity) {
        tcoGaugeUpkeepRepository.add(gaugeUpkeepEntity);
    }

    @Override
    public void edit(TcoGaugeUpkeepEntity gaugeUpkeepEntity) {
        tcoGaugeUpkeepRepository.edit(gaugeUpkeepEntity);
    }

    @Override
    public PageResult<TcoGaugeUpkeepEntity> pageQuery(TcoGaugeUpkeepQueryEntity gaugeUpkeepQueryEntity, PageQueryEntity pageQueryEntity) {
        PageResult<TcoGaugeUpkeepEntity> pageResult = tcoGaugeUpkeepRepository.pageQuery(gaugeUpkeepQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

}