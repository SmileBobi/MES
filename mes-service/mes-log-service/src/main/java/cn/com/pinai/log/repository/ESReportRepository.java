package cn.com.pinai.log.repository;

import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.log.bean.entity.ESReportEntity;
import cn.com.pinai.log.bean.entity.UacLogEntity;
import cn.com.pinai.log.bean.entity.UacLogQueryEntity;

import java.text.ParseException;

/**
* <p>
* 日志表 数据操作层
* </p>
*
* @author linpl
* @since 2022-01-19 21:02:32
*/
public interface ESReportRepository {

    PageResult<MaterialProduceReportEntity> pageQuery(MaterialProduceReportQueryEntity uacLogQueryEntity, PageQueryEntity pageQueryEntity);

}