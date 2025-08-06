package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.PrWorkProcedureOutput;
import cn.com.pinai.center.bean.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.center.bean.entity.PrWorkProcedureEntity;
import cn.com.pinai.center.bean.entity.PrWorkProcedureQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author
 * @since 2022-01-04 10:46:59
 */
public interface PrWorkProcedureService {
    void add(PrWorkProcedureEntity prWorkProcedureEntity);

    void edit(PrWorkProcedureEntity prWorkProcedureEntity);

    PageResult<PrWorkProcedureEntity> pageQuery(PrWorkProcedureQueryEntity prWorkProcedureQueryEntity, PageQueryEntity
            pageQueryEntity);

    /**
     * 查询工艺路线工序
     *
     * @param prWorkProcedureQueryEntity
     * @return
     */
    List<PrWorkProcedureOutput> queryAllByProcessCode(PrWorkProcedureQueryEntity prWorkProcedureQueryEntity);

    PrWorkProcedureEntity queryById(String id);

    /**
     * 前置非扫码报工
     *
     * @param id
     * @return
     */
    List<PrWorkProcedureEntity> queryNonScanBeforeById(String id);

    List<PrWorkProcedureEntity> queryNonScanReportByProcessCode(String processCode);

    PrWorkProcedureEntity getOneByProcessCodeAndWorkProcedureCode(String processCode, String workProcedureCode);

    List<PrWorkProcedureOutput> queryAllWorkProcedure(String materialCode);

    Response queryAllReportWorkProcedure(String materialCode);
}
