package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.api.req.NonScanReportReq;
import cn.com.pinai.center.bean.api.resp.NonScanReportOutput;
import cn.com.pinai.center.bean.api.resp.NonScanReportRes;
import cn.com.pinai.center.bean.dataobject.NonScanReportDo;
import cn.com.pinai.center.bean.entity.NonScanReportQueryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NonScanReportMapper extends BaseMapper<NonScanReportDo> {
    IPage<NonScanReportRes> query(Page page, @Param("entity")NonScanReportQueryEntity entity);
    List<NonScanReportOutput> queryAll(@Param("entity")NonScanReportReq req);
}
