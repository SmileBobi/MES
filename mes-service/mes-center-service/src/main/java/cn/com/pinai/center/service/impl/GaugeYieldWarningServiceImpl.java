package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeYieldWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningQueryEntity;
import cn.com.pinai.center.repository.GaugeYieldWarningRepository;
import cn.com.pinai.center.service.GaugeYieldWarningService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.IdGenerator;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
* <p>
* 冶具良率预警 服务实现类
* </p>
*
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
@Service
public class GaugeYieldWarningServiceImpl implements GaugeYieldWarningService {

    @Resource
    private GaugeYieldWarningRepository gaugeYieldWarningRepository;
//    @Resource
//    private IdGenerator idGenerator;

    @Override
    public void add(GaugeYieldWarningEntity gaugeYieldWarningEntity) {
        // 生成序列号
//        gaugeYieldWarningEntity.setWarningId(idGenerator.generatorEquipmentYieldWarningCode());
        gaugeYieldWarningEntity.setWarningTime(new Date());
        gaugeYieldWarningRepository.add(gaugeYieldWarningEntity);
    }

    @Override
    public PageResult<GaugeYieldWarningEntity> pageQuery(GaugeYieldWarningQueryEntity gaugeYieldWarningQueryEntity, PageQueryEntity
    pageQueryEntity) {
        return gaugeYieldWarningRepository.pageQuery(gaugeYieldWarningQueryEntity, pageQueryEntity);
    }

    @Override
    public Long getWarningTotal(GaugeYieldWarningQueryEntity gaugeYieldWarningQueryEntity) {
        return gaugeYieldWarningRepository.count(gaugeYieldWarningQueryEntity);
    }

    @Override
    public List<GaugeYieldWarningEntity> list(GaugeYieldWarningQueryEntity gaugeyieldwarningqueryentity) {
        return gaugeYieldWarningRepository.list(gaugeyieldwarningqueryentity);
    }

    @Override
    public GaugeYieldWarningEntity getLast(String equipmentId) {
        return gaugeYieldWarningRepository.getLast(equipmentId);
    }
}