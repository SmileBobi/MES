package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.BlisterBoxReportOutput;
import cn.com.pinai.center.bean.entity.BlisterBoxReportEntity;
import cn.com.pinai.center.bean.entity.BlisterBoxReportQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 吸塑盒报工表 服务类
* </p>
*
* @author pinai
* @since 2023-06-20 08:47:25
*/
public interface BlisterBoxReportService {
    void add(BlisterBoxReportEntity blisterBoxReportEntity);

    void edit(BlisterBoxReportEntity blisterBoxReportEntity);

    PageResult<BlisterBoxReportEntity> pageQuery(BlisterBoxReportQueryEntity blisterBoxReportQueryEntity, PageQueryEntity
            pageQueryEntity);

    List<BlisterBoxReportEntity> queryList(BlisterBoxReportQueryEntity blisterBoxReportQueryEntity);

    List<BlisterBoxReportOutput> entitiesToOutList(List<BlisterBoxReportEntity> pageResult);
}
