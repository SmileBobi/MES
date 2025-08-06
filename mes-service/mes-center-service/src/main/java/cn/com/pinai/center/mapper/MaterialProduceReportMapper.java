package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.api.resp.ReportDateOutInfo;
import cn.com.pinai.center.bean.dataobject.MaterialProduceReportDO;
import cn.com.pinai.center.bean.entity.*;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 物料工序报工表 Mapper 接口
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
public interface MaterialProduceReportMapper extends BaseMapper<MaterialProduceReportDO> {
    /**
     * 报工统计数
     * @param queryEntity 查询条件
     * @return {@link List < ProcessRouteDetailsEntity >}
     */
    ReportCensusEntity getReportCensus(ReportCensusQueryEntity queryEntity);

    /**
     * 工序产量
     * @param queryEntity 查询条件
     * @return
     */
    ProcedureYieldEntity getProcedureYield(ProcedureYieldQueryEntity queryEntity);

    /**
     * 生产异常统计
     * @param entity
     * @return
     */
    List<ErrorCensusEntity> getErrorCensus(ProductionErrorCensusEntity entity);

    /**
     * 按序列号批量查询报工时间
     * @param queryList
     * @return
     */
    List<ReportDateOutInfo> getMaterialProduceReportByCode(@Param("queryList") List<String> queryList);

    void updateTableBySql(String sql);

    int countBySql(String sql);
}
