package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.PrWorkProcedureEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteEntity;
import cn.com.pinai.center.bean.entity.TorsionControlRuleEntity;
import cn.com.pinai.center.bean.entity.TorsionControlRuleQueryEntity;
import cn.com.pinai.center.constant.ControlRuleResponseCode;
import cn.com.pinai.center.converter.TorsionControlRuleConverter;
import cn.com.pinai.center.repository.TorsionControlRuleRepository;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.center.service.ProcessRouteService;
import cn.com.pinai.center.service.TorsionControlRuleService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TorsionControlRuleServiceImpl implements TorsionControlRuleService {

    @Resource
    private TorsionControlRuleRepository torsionControlRuleRepository;
    @Resource
    private TorsionControlRuleConverter torsionControlRuleConverter;
    @Resource
    private UserFeign userFeign;
    @Resource
    private ProcessRouteService processRouteService;
    @Resource
    private PrWorkProcedureService prWorkProcedureService;


    @Override
    public boolean add(TorsionControlRuleEntity torsionControlRuleEntity) {
        ProcessRouteEntity entity = processRouteService.detail(torsionControlRuleEntity.getMaterialCode());
        Assert.notNull(entity, ControlRuleResponseCode.PROCESS_ROUTE_NOT_EXISTS, torsionControlRuleEntity.getMaterialCode());
        PrWorkProcedureEntity workProcedureEntity = prWorkProcedureService.getOneByProcessCodeAndWorkProcedureCode(entity.getCode(), torsionControlRuleEntity.getProduceCode());
        Assert.notNull(workProcedureEntity, ControlRuleResponseCode.WORK_PROCEDURE_NOT_EXISTS, torsionControlRuleEntity.getProduceCode());
        torsionControlRuleEntity.setProduce(workProcedureEntity.getWorkProcedureName());
        // 物料编码+制造站别+标准名称为联合主键，不可重复
        TorsionControlRuleEntity torsionControlRuleRepositoryOne = torsionControlRuleRepository.getOne(torsionControlRuleEntity.getMaterialCode(), torsionControlRuleEntity.getProduce(), torsionControlRuleEntity.getStandard());
        Assert.isNull(torsionControlRuleRepositoryOne, ControlRuleResponseCode.PULL_CONTROL_RULE_ID_EXISTS, torsionControlRuleEntity.getStandard());
        return torsionControlRuleRepository.add(torsionControlRuleEntity);
    }

    @Override
    public boolean edit(TorsionControlRuleEntity torsionControlRuleEntity) {
        ProcessRouteEntity processRouteEntity = processRouteService.detail(torsionControlRuleEntity.getMaterialCode());
        Assert.notNull(processRouteEntity, ControlRuleResponseCode.PROCESS_ROUTE_NOT_EXISTS, torsionControlRuleEntity.getMaterialCode());
        PrWorkProcedureEntity workProcedureEntity = prWorkProcedureService.getOneByProcessCodeAndWorkProcedureCode(processRouteEntity.getCode(), torsionControlRuleEntity.getProduceCode());
        Assert.notNull(workProcedureEntity, ControlRuleResponseCode.WORK_PROCEDURE_NOT_EXISTS, torsionControlRuleEntity.getProduceCode());
        torsionControlRuleEntity.setProduce(workProcedureEntity.getWorkProcedureName());
        // 校验重复
        TorsionControlRuleEntity entity = torsionControlRuleRepository.getOneExcludingId(torsionControlRuleEntity.getMaterialCode(), torsionControlRuleEntity.getProduce(), torsionControlRuleEntity.getStandard(), torsionControlRuleEntity.getId());
        Assert.isNull(entity, ControlRuleResponseCode.PULL_CONTROL_RULE_ID_EXISTS, torsionControlRuleEntity.getStandard());
        return torsionControlRuleRepository.edit(torsionControlRuleEntity);
    }

    @Override
    public boolean delete(String id) {
        return torsionControlRuleRepository.delete(id);
    }

    @Override
    public PageResult<TorsionControlRuleEntity> pageQuery(TorsionControlRuleQueryEntity torsionControlRuleQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(torsionControlRuleQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), torsionControlRuleQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                torsionControlRuleQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TorsionControlRuleEntity> pageResult = torsionControlRuleRepository.pageQuery(torsionControlRuleQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<TorsionControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode) {
        return torsionControlRuleRepository.listByMaterialCodeAndProduceCode(materialCode, produceCode);
    }

    @Override
    public TorsionControlRuleEntity getOne(String materialCode, String produceCode, String standard) {
        return torsionControlRuleRepository.getOne(materialCode, produceCode, standard);
    }
}
