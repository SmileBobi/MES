package cn.com.pinai.log.service.impl;

import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.log.bean.api.resp.ESReportOutInfo;
import cn.com.pinai.log.bean.entity.ESReportEntity;
import cn.com.pinai.log.bean.entity.UacLogEntity;
import cn.com.pinai.log.bean.entity.UacLogQueryEntity;
import cn.com.pinai.log.converter.ESReportConverter;
import cn.com.pinai.log.repository.ESReportRepository;
import cn.com.pinai.log.repository.UacLogRepository;
import cn.com.pinai.log.service.ESReportService;
import cn.com.pinai.log.service.UacLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* <p>
* 日志表 服务实现类
* </p>
*
* @author linpl
* @since 2022-01-19 21:02:32
*/
@Service
public class ESReportServiceImpl implements ESReportService {

    @Resource
    private ESReportRepository esReportRepository;

    @Resource
    private ESReportConverter esReportConverter;

    @Override
    public PageResult<MaterialProduceReportEntity> pageQuery(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity pageQueryEntity) {
        return esReportRepository.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
    }

    @Override
    public PageResult<ESReportOutInfo> pageEntityToPageOut(PageResult<MaterialProduceReportEntity> pageResult) {
        return esReportConverter.pageEntityToPageOut(pageResult);
    }
}