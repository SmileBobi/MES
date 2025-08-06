package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.PrWorkProcedureEntity;
import cn.com.pinai.center.bean.entity.PrWorkProcedureQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author
 * @since 2022-01-04 10:46:59
 */
public interface PrWorkProcedureRepository {

    boolean add(PrWorkProcedureEntity prWorkProcedureEntity);

    boolean edit(PrWorkProcedureEntity prWorkProcedureEntity);

    PageResult<PrWorkProcedureEntity> pageQuery(PrWorkProcedureQueryEntity prWorkProcedureQueryEntity, PageQueryEntity pageQueryEntity);

    List<PrWorkProcedureEntity> list(PrWorkProcedureQueryEntity prWorkProcedureQueryEntity);

    List<PrWorkProcedureEntity> queryAllByProcessCode(String processCode);

    Boolean deleteByProcessCode(String code);

    Boolean addList(List<PrWorkProcedureEntity> procedureEntities);

    PrWorkProcedureEntity queryById(String id);

    List<PrWorkProcedureEntity> queryNonScanBeforeById(String id);

    List<PrWorkProcedureEntity> queryNonScanReportByProcessCode(String processCode);

    PrWorkProcedureEntity getOneByProcessCodeAndWorkProcedureCode(String processCode, String workProcedureCode);

    List<PrWorkProcedureEntity> queryAllReportWorkProcedure(String code);
}