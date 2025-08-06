package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.BlisterBoxReportEntity;
import cn.com.pinai.center.bean.entity.BlisterBoxReportQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 吸塑盒报工表 数据操作层
* </p>
*
* @author pinai
* @since 2023-06-20 08:47:25
*/
public interface BlisterBoxReportRepository {

    boolean add(BlisterBoxReportEntity blisterBoxReportEntity);

    boolean edit(BlisterBoxReportEntity blisterBoxReportEntity);

    PageResult<BlisterBoxReportEntity> pageQuery(BlisterBoxReportQueryEntity blisterBoxReportQueryEntity, PageQueryEntity pageQueryEntity);

    List<BlisterBoxReportEntity> list(BlisterBoxReportQueryEntity blisterBoxReportQueryEntity);
}