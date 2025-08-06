package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepWarningQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningQueryEntity;
import cn.com.pinai.center.repository.GaugeUpkeepWarningRepository;
import cn.com.pinai.center.repository.GaugeUpkeepWarningRepository;
import cn.com.pinai.center.service.GaugeUpkeepWarningService;
import cn.com.pinai.center.service.GaugeUpkeepWarningService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.MaintenanceWarningEnum;
import cn.com.pinai.core.constant.UpkeepWarningEnum;
import cn.com.pinai.service.relation.InjectRelation;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
* <p>
* 冶具保养预警 服务实现类
* </p>
*
 * @author junhe
 * @since 2024-03-15 09:51:48
 */
@Service
public class GaugeUpkeepWarningServiceImpl implements GaugeUpkeepWarningService {

    @Resource
    private GaugeUpkeepWarningRepository gaugeUpkeepWarningRepository;
//    @Resource
//    private IdGenerator idGenerator;

    @Override
    public PageResult<GaugeUpkeepWarningEntity> pageQuery(GaugeUpkeepWarningQueryEntity gaugeUpkeepWarningQueryEntity, PageQueryEntity
    pageQueryEntity) {
        PageResult<GaugeUpkeepWarningEntity> pageResult = gaugeUpkeepWarningRepository.pageQuery(gaugeUpkeepWarningQueryEntity, pageQueryEntity);
        List<GaugeUpkeepWarningEntity> data = pageResult.getData();
        for (GaugeUpkeepWarningEntity entity : data) {
            String statusDesc = UpkeepWarningEnum.getDescByStatus(entity.getStatus());
            entity.setStatusDesc(statusDesc);
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public long getWarningTotal() {
        return gaugeUpkeepWarningRepository.count();
    }
}