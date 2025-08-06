package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.StationYieldWarningEntity;
import cn.com.pinai.center.bean.entity.StationYieldWarningQueryEntity;
import cn.com.pinai.center.repository.StationYieldWarningRepository;
import cn.com.pinai.center.service.StationYieldWarningService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
* <p>
* 工站良率预警 服务实现类
* </p>
*
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
@Service
public class StationYieldWarningServiceImpl implements StationYieldWarningService {

    @Resource
    private StationYieldWarningRepository stationYieldWarningRepository;

    @Override
    public void add(StationYieldWarningEntity stationYieldWarningEntity) {
        stationYieldWarningEntity.setStatisticsTime(new Date());
        stationYieldWarningRepository.add(stationYieldWarningEntity);
    }

    @Override
    public PageResult<StationYieldWarningEntity> pageQuery(StationYieldWarningQueryEntity stationYieldWarningQueryEntity, PageQueryEntity
    pageQueryEntity) {
        return stationYieldWarningRepository.pageQuery(stationYieldWarningQueryEntity, pageQueryEntity);
    }

    @Override
    public List<StationYieldWarningEntity> listQuery(StationYieldWarningQueryEntity stationYieldWarningQueryEntity, PageQueryEntity pageQueryEntity) {
        return stationYieldWarningRepository.listQuery(stationYieldWarningQueryEntity, pageQueryEntity);
    }
}