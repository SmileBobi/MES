package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.resp.PrWorkProcedureOutput;
import cn.com.pinai.center.bean.entity.PrWorkProcedureEntity;
import cn.com.pinai.center.bean.entity.PrWorkProcedureQueryEntity;
import cn.com.pinai.center.bean.entity.PrWpEquipmentEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.converter.PrWorkProcedureConverter;
import cn.com.pinai.center.repository.PrWorkProcedureRepository;
import cn.com.pinai.center.repository.PrWpEquipmentRepository;
import cn.com.pinai.center.repository.ProcessRouteRepository;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author
 * @since 2022-01-04 10:46:59
 */
@Service
@Slf4j
public class PrWorkProcedureServiceImpl implements PrWorkProcedureService {

    @Resource
    private PrWorkProcedureRepository prWorkProcedureRepository;

    @Resource
    private PrWpEquipmentRepository prWpEquipmentRepository;

    @Resource
    private PrWorkProcedureConverter prWorkProcedureConverter;

    @Resource
    private ProcessRouteRepository processRouteRepository;

    @Override
    public void add(PrWorkProcedureEntity prWorkProcedureEntity) {
        // TODO:校验重复、生成序列号
        prWorkProcedureRepository.add(prWorkProcedureEntity);
    }

    @Override
    public void edit(PrWorkProcedureEntity prWorkProcedureEntity) {
        prWorkProcedureRepository.edit(prWorkProcedureEntity);
    }

    @Override
    public PageResult<PrWorkProcedureEntity> pageQuery(PrWorkProcedureQueryEntity prWorkProcedureQueryEntity, PageQueryEntity
            pageQueryEntity) {
        return prWorkProcedureRepository.pageQuery(prWorkProcedureQueryEntity, pageQueryEntity);
    }

    @Override
    public List<PrWorkProcedureOutput> queryAllByProcessCode(PrWorkProcedureQueryEntity prWorkProcedureQueryEntity) {
        return queryAllByProcessCode(prWorkProcedureQueryEntity.getProcessCode());
    }

    @Override
    public List<PrWorkProcedureEntity> queryNonScanReportByProcessCode(String processCode) {
        return prWorkProcedureRepository.queryNonScanReportByProcessCode(processCode);
    }

    @Override
    public PrWorkProcedureEntity queryById(String id) {
        return prWorkProcedureRepository.queryById(id);
    }

    @Override
    public List<PrWorkProcedureEntity> queryNonScanBeforeById(String id) {
        return prWorkProcedureRepository.queryNonScanBeforeById(id);
    }

    @Override
    public PrWorkProcedureEntity getOneByProcessCodeAndWorkProcedureCode(String processCode, String workProcedureCode) {
        return prWorkProcedureRepository.getOneByProcessCodeAndWorkProcedureCode(processCode, workProcedureCode);
    }

    @Override
    public List<PrWorkProcedureOutput> queryAllWorkProcedure(String materialCode) {
        ProcessRouteEntity processRouteEntity = processRouteRepository.getByMaterialCode(materialCode);
        if(processRouteEntity == null){
            return null;
        }
        return queryAllByProcessCode(processRouteEntity.getCode());
    }

    private List<PrWorkProcedureOutput> queryAllByProcessCode(String processCode){
        List<PrWorkProcedureEntity> prWorkProcedureEntities = prWorkProcedureRepository.queryAllByProcessCode(processCode);
        List<PrWorkProcedureOutput> prWorkProcedureOutputs = prWorkProcedureConverter.entitiesToOutList(prWorkProcedureEntities);
        for (PrWorkProcedureOutput p : prWorkProcedureOutputs) {
            List<PrWpEquipmentEntity> prWpEquipmentEntities = prWpEquipmentRepository.getEquipmentByCode(p.getProcessCode(), p.getWorkProcedureCode());
            List<String> equipmentList = new ArrayList<>();
            for (PrWpEquipmentEntity equipmentEntity :prWpEquipmentEntities) {
                equipmentList.add(equipmentEntity.getEquipmentId());
            }
            p.setEquipmentList(equipmentList);
        }
        return prWorkProcedureOutputs;
    }

    @Override
    public Response queryAllReportWorkProcedure(String materialCode) {
        ProcessRouteEntity processRouteEntity = processRouteRepository.getByMaterialCode(materialCode);
        if(processRouteEntity == null){
            return Response.fail(BasicDataResponseCode.PROCESS_ROUTE_STATUS_FAIL, materialCode);
        }
        List<PrWorkProcedureEntity> prWorkProcedureEntities = prWorkProcedureRepository.queryAllReportWorkProcedure(processRouteEntity.getCode());
        return Response.ok(prWorkProcedureConverter.entitiesToInfos(prWorkProcedureEntities));
    }
}