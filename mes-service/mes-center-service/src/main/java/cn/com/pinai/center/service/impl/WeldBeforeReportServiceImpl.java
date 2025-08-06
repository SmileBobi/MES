package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.WeldBeforeReportEntity;
import cn.com.pinai.center.bean.entity.WeldBeforeReportQueryEntity;
import cn.com.pinai.center.repository.WeldBeforeReportRepository;
import cn.com.pinai.center.service.WeldBeforeReportService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* <p>
* 3514线焊接前报工明细表 服务实现类
* </p>
*
* @author pinai
* @since 2024-04-17 14:28:59
*/
@Service
public class WeldBeforeReportServiceImpl implements WeldBeforeReportService {

    @Resource
    private WeldBeforeReportRepository weldBeforeReportRepository;

    @Override
    public void add(WeldBeforeReportEntity weldBeforeReportEntity) {
        // TODO:校验重复、生成序列号
        weldBeforeReportRepository.add(weldBeforeReportEntity);
    }

    @Override
    public void edit(WeldBeforeReportEntity weldBeforeReportEntity) {
        weldBeforeReportRepository.edit(weldBeforeReportEntity);
    }

    @Override
    public PageResult<WeldBeforeReportEntity> pageQuery(WeldBeforeReportQueryEntity weldBeforeReportQueryEntity, PageQueryEntity
    pageQueryEntity) {
        return weldBeforeReportRepository.pageQuery(weldBeforeReportQueryEntity, pageQueryEntity);
    }

}