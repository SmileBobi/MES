package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.FirstSampleReportDO;
import cn.com.pinai.center.bean.entity.FirstSampleReportEntity;
import cn.com.pinai.center.bean.entity.FirstSampleReportQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 首样报告 数据操作层
* </p>
*
* @author pinai
* @since 2024-05-29 15:13:19
*/
public interface FirstSampleReportRepository {

    boolean add(List<FirstSampleReportDO> data);

    boolean edit(FirstSampleReportEntity firstSampleReportEntity);

    PageResult<FirstSampleReportEntity> pageQuery(FirstSampleReportQueryEntity firstSampleReportQueryEntity, PageQueryEntity pageQueryEntity);

    List<FirstSampleReportEntity> list(FirstSampleReportQueryEntity firstSampleReportQueryEntity);
}