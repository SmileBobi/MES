package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.FirstSampleReportEntity;
import cn.com.pinai.center.bean.entity.FirstSampleReportQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 首样报告 服务类
* </p>
*
* @author pinai
* @since 2024-05-29 15:13:19
*/
public interface FirstSampleReportService {
    void add(FirstSampleReportEntity firstSampleReportEntity);

    void edit(FirstSampleReportEntity firstSampleReportEntity);

    PageResult<FirstSampleReportEntity> pageQuery(FirstSampleReportQueryEntity firstSampleReportQueryEntity, PageQueryEntity
            pageQueryEntity);

    List<FirstSampleReportEntity> queryList(FirstSampleReportQueryEntity firstSampleReportQueryEntity);
}
