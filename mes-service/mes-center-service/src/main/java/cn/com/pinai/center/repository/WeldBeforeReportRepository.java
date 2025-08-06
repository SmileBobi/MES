package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.WeldBeforeReportEntity;
import cn.com.pinai.center.bean.entity.WeldBeforeReportQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 3514线焊接前报工明细表 数据操作层
* </p>
*
* @author pinai
* @since 2024-04-17 14:28:59
*/
public interface WeldBeforeReportRepository {

    boolean add(WeldBeforeReportEntity weldBeforeReportEntity);

    boolean edit(WeldBeforeReportEntity weldBeforeReportEntity);

    PageResult<WeldBeforeReportEntity> pageQuery(WeldBeforeReportQueryEntity weldBeforeReportQueryEntity, PageQueryEntity pageQueryEntity);

    List<WeldBeforeReportEntity> list(WeldBeforeReportQueryEntity weldBeforeReportQueryEntity);

    WeldBeforeReportEntity getByMaterialProductionCodeAndPointInfo(String materialProductionCode, Integer pointInfo);

    List<WeldBeforeReportEntity> getByMaterialProductionCode(String materialProductionCode);

    List<WeldBeforeReportEntity> getInfoByGaugeCodeAndPositions(String gaugeCode,List<String> positions, List<String> productionCodes);
}