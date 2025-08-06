package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordEntity;
import cn.com.pinai.center.repository.GaugeUpkeepItemsRepository;
import cn.com.pinai.center.service.GaugeUpkeepService;
import cn.com.pinai.center.bean.entity.GaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.relation.InjectRelation;
import io.netty.util.internal.StringUtil;
import org.springframework.stereotype.Service;
import cn.com.pinai.center.repository.GaugeUpkeepRepository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2022-04-27 15:17:08
 */
@Service
public class GaugeUpkeepServiceImpl implements GaugeUpkeepService {

    @Resource
    private GaugeUpkeepRepository gaugeUpkeepRepository;

    @Resource
    private GaugeUpkeepItemsRepository gaugeUpkeepItemsRepository;

    @Override
    public void add(GaugeUpkeepEntity gaugeUpkeepEntity) {
        gaugeUpkeepRepository.add(gaugeUpkeepEntity);
    }

    @Override
    public void edit(GaugeUpkeepEntity gaugeUpkeepEntity) {
        gaugeUpkeepRepository.edit(gaugeUpkeepEntity);
    }

    @Override
    public PageResult<GaugeUpkeepEntity> pageQuery(GaugeUpkeepQueryEntity gaugeUpkeepQueryEntity, PageQueryEntity pageQueryEntity) {
        PageResult<GaugeUpkeepEntity> pageResult = gaugeUpkeepRepository.pageQuery(gaugeUpkeepQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }


    @Override
    public boolean endGaugeUpkeepNew(GaugeUpkeepEntity upkeepEntity,List<Integer> upkeepItems) {
        StringBuffer content = new StringBuffer();
        upkeepItems.forEach(id -> {
            content.append(gaugeUpkeepItemsRepository.getOneById(id).getContent() + ",");
        });
        if(!StringUtil.isNullOrEmpty(String.valueOf(content))){
            upkeepEntity.setUpkeepContent(content.toString().substring(0, content.toString().length() - 1));
        }
        return gaugeUpkeepRepository.endGaugeUpkeepNew(upkeepEntity.getId(),upkeepEntity.getUpkeepContent());
    }

}