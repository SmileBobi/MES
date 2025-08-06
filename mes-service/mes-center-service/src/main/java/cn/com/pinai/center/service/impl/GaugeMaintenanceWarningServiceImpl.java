package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningQueryEntity;
import cn.com.pinai.center.repository.GaugeMaintenanceWarningRepository;
import cn.com.pinai.center.service.GaugeMaintenanceWarningService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.GaugeTypeEnum;
import cn.com.pinai.core.constant.MaintenanceWarningEnum;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.constant.UpkeepEnum;
import cn.com.pinai.service.relation.InjectRelation;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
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
public class GaugeMaintenanceWarningServiceImpl implements GaugeMaintenanceWarningService {

    @Resource
    private GaugeMaintenanceWarningRepository gaugeMaintenanceWarningRepository;
//    @Resource
//    private IdGenerator idGenerator;

    @Override
    public PageResult<GaugeMaintenanceWarningEntity> pageQuery(GaugeMaintenanceWarningQueryEntity gaugeMaintenanceWarningQueryEntity, PageQueryEntity
    pageQueryEntity) {
        PageResult<GaugeMaintenanceWarningEntity> pageResult = gaugeMaintenanceWarningRepository.pageQuery(gaugeMaintenanceWarningQueryEntity, pageQueryEntity);
        List<GaugeMaintenanceWarningEntity> data = pageResult.getData();
        for (GaugeMaintenanceWarningEntity entity : data) {
            String statusDesc = MaintenanceWarningEnum.getDescByStatus(entity.getStatus());
            entity.setStatusDesc(statusDesc);
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public long getWarningTotal() {
        return gaugeMaintenanceWarningRepository.count();
    }
}