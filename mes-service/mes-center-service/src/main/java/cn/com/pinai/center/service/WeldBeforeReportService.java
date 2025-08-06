package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.WeldBeforeReportEntity;
import cn.com.pinai.center.bean.entity.WeldBeforeReportQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
* <p>
* 3514线焊接前报工明细表 服务类
* </p>
*
* @author pinai
* @since 2024-04-17 14:28:59
*/
public interface WeldBeforeReportService {
    void add(WeldBeforeReportEntity weldBeforeReportEntity);

    void edit(WeldBeforeReportEntity weldBeforeReportEntity);

    PageResult<WeldBeforeReportEntity> pageQuery(WeldBeforeReportQueryEntity weldBeforeReportQueryEntity, PageQueryEntity
            pageQueryEntity);
}
