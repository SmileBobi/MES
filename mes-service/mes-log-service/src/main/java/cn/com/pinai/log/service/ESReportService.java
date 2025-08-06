package cn.com.pinai.log.service;

import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.log.bean.api.resp.ESReportOutInfo;

/**
* <p>
* 报工表 服务类
* </p>
*
* @author sw
* @since 2022-10-08 21:02:32
*/
public interface ESReportService {
    PageResult<MaterialProduceReportEntity> pageQuery(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity
            pageQueryEntity);

    PageResult<ESReportOutInfo> pageEntityToPageOut(PageResult<MaterialProduceReportEntity> pageResult);
}
