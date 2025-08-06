package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.PrWorkProcedureEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteEntity;
import cn.com.pinai.center.bean.entity.PullControlRuleEntity;
import cn.com.pinai.center.bean.entity.PullControlRuleQueryEntity;
import cn.com.pinai.center.constant.ControlRuleResponseCode;
import cn.com.pinai.center.converter.PullControlRuleConverter;
import cn.com.pinai.center.repository.PullControlRuleRepository;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.center.service.ProcessRouteService;
import cn.com.pinai.center.service.PullControlRuleService;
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
public class PullControlRuleServiceImpl implements PullControlRuleService {

    @Resource
    private PullControlRuleRepository pullControlRuleRepository;
    @Resource
    private PullControlRuleConverter pullControlRuleConverter;
    @Resource
    private UserFeign userFeign;
    @Resource
    private ProcessRouteService processRouteService;
    @Resource
    private PrWorkProcedureService prWorkProcedureService;


    @Override
    public boolean add(PullControlRuleEntity pullControlRuleEntity) {
        ProcessRouteEntity entity = processRouteService.detail(pullControlRuleEntity.getMaterialCode());
        Assert.notNull(entity, ControlRuleResponseCode.PROCESS_ROUTE_NOT_EXISTS, pullControlRuleEntity.getMaterialCode());
        PrWorkProcedureEntity workProcedureEntity = prWorkProcedureService.getOneByProcessCodeAndWorkProcedureCode(entity.getCode(), pullControlRuleEntity.getProduceCode());
        Assert.notNull(workProcedureEntity, ControlRuleResponseCode.WORK_PROCEDURE_NOT_EXISTS, pullControlRuleEntity.getProduceCode());
        pullControlRuleEntity.setProduce(workProcedureEntity.getWorkProcedureName());
        // 物料编码+制造站别+标准名称为联合主键，不可重复
        PullControlRuleEntity pullControlRuleRepositoryOne = pullControlRuleRepository.getOne(pullControlRuleEntity.getMaterialCode(), pullControlRuleEntity.getProduce(), pullControlRuleEntity.getStandardName());
        Assert.isNull(pullControlRuleRepositoryOne, ControlRuleResponseCode.PULL_CONTROL_RULE_ID_EXISTS, pullControlRuleEntity.getStandardName());
        return pullControlRuleRepository.add(pullControlRuleEntity);
    }

    @Override
    public boolean edit(PullControlRuleEntity pullControlRuleEntity) {
        ProcessRouteEntity processRouteEntity = processRouteService.detail(pullControlRuleEntity.getMaterialCode());
        Assert.notNull(processRouteEntity, ControlRuleResponseCode.PROCESS_ROUTE_NOT_EXISTS, pullControlRuleEntity.getMaterialCode());
        PrWorkProcedureEntity workProcedureEntity = prWorkProcedureService.getOneByProcessCodeAndWorkProcedureCode(processRouteEntity.getCode(), pullControlRuleEntity.getProduceCode());
        Assert.notNull(workProcedureEntity, ControlRuleResponseCode.WORK_PROCEDURE_NOT_EXISTS, pullControlRuleEntity.getProduceCode());
        pullControlRuleEntity.setProduce(workProcedureEntity.getWorkProcedureName());
        // 校验重复
        PullControlRuleEntity entity = pullControlRuleRepository.getOneExcludingId(pullControlRuleEntity.getMaterialCode(), pullControlRuleEntity.getProduce(), pullControlRuleEntity.getStandardName(), pullControlRuleEntity.getId());
        Assert.isNull(entity, ControlRuleResponseCode.PULL_CONTROL_RULE_ID_EXISTS, pullControlRuleEntity.getStandard());
        return pullControlRuleRepository.edit(pullControlRuleEntity);
    }

    @Override
    public boolean delete(String id) {
        return pullControlRuleRepository.delete(id);
    }

    @Override
    public PageResult<PullControlRuleEntity> pageQuery(PullControlRuleQueryEntity pullControlRuleQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(pullControlRuleQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), pullControlRuleQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                pullControlRuleQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<PullControlRuleEntity> pageResult = pullControlRuleRepository.pageQuery(pullControlRuleQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<PullControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode) {
        return pullControlRuleRepository.listByMaterialCodeAndProduceCode(materialCode, produceCode);
    }

    @Override
    public PullControlRuleEntity getOne(String materialCode, String produceCode, String standardName) {
        return pullControlRuleRepository.getOne(materialCode, produceCode, standardName);
    }
}
