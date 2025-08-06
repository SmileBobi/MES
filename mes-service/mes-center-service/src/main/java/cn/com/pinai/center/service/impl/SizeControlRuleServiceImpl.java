package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.PrWorkProcedureEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteEntity;
import cn.com.pinai.center.bean.entity.SizeControlRuleEntity;
import cn.com.pinai.center.bean.entity.SizeControlRuleQueryEntity;
import cn.com.pinai.center.constant.ControlRuleResponseCode;
import cn.com.pinai.center.converter.SizeControlRuleConverter;
import cn.com.pinai.center.repository.SizeControlRuleRepository;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.center.service.ProcessRouteService;
import cn.com.pinai.center.service.SizeControlRuleService;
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
public class SizeControlRuleServiceImpl implements SizeControlRuleService {

    @Resource
    private SizeControlRuleRepository sizeControlRuleRepository;
    @Resource
    private SizeControlRuleConverter sizeControlRuleConverter;
    @Resource
    private UserFeign userFeign;
    @Resource
    private ProcessRouteService processRouteService;
    @Resource
    private PrWorkProcedureService prWorkProcedureService;

    @Override
    public boolean add(SizeControlRuleEntity sizeControlRuleEntity) {
        ProcessRouteEntity entity = processRouteService.detail(sizeControlRuleEntity.getMaterialCode());
        Assert.notNull(entity, ControlRuleResponseCode.PROCESS_ROUTE_NOT_EXISTS, sizeControlRuleEntity.getMaterialCode());
        PrWorkProcedureEntity workProcedureEntity = prWorkProcedureService.getOneByProcessCodeAndWorkProcedureCode(entity.getCode(), sizeControlRuleEntity.getProduceCode());
        Assert.notNull(workProcedureEntity, ControlRuleResponseCode.WORK_PROCEDURE_NOT_EXISTS, sizeControlRuleEntity.getProduceCode());
        sizeControlRuleEntity.setProduce(workProcedureEntity.getWorkProcedureName());
        // 物料编码+制造站别+尺寸标准为联合主键，不可重复
        SizeControlRuleEntity sizeControlRuleRepositoryOne = sizeControlRuleRepository.getOne(sizeControlRuleEntity.getMaterialCode(), sizeControlRuleEntity.getProduceCode(), sizeControlRuleEntity.getStandard());
        Assert.isNull(sizeControlRuleRepositoryOne, ControlRuleResponseCode.SIZE_CONTROL_RULE_ID_EXISTS, sizeControlRuleEntity.getStandard());
        return sizeControlRuleRepository.add(sizeControlRuleEntity);
    }

    @Override
    public boolean edit(SizeControlRuleEntity sizeControlRuleEntity) {
        ProcessRouteEntity processRouteEntity = processRouteService.detail(sizeControlRuleEntity.getMaterialCode());
        Assert.notNull(processRouteEntity, ControlRuleResponseCode.PROCESS_ROUTE_NOT_EXISTS, sizeControlRuleEntity.getMaterialCode());
        PrWorkProcedureEntity workProcedureEntity = prWorkProcedureService.getOneByProcessCodeAndWorkProcedureCode(processRouteEntity.getCode(), sizeControlRuleEntity.getProduceCode());
        Assert.notNull(workProcedureEntity, ControlRuleResponseCode.WORK_PROCEDURE_NOT_EXISTS, sizeControlRuleEntity.getProduceCode());
        sizeControlRuleEntity.setProduce(workProcedureEntity.getWorkProcedureName());
        // 校验重复
        SizeControlRuleEntity entity = sizeControlRuleRepository.getOneExcludingId(sizeControlRuleEntity.getMaterialCode(), sizeControlRuleEntity.getProduceCode(), sizeControlRuleEntity.getStandard(), sizeControlRuleEntity.getId());
        Assert.isNull(entity, ControlRuleResponseCode.SIZE_CONTROL_RULE_ID_EXISTS, sizeControlRuleEntity.getStandard());
        return sizeControlRuleRepository.edit(sizeControlRuleEntity);
    }

    @Override
    public boolean delete(String id) {
        return sizeControlRuleRepository.delete(id);
    }

    @Override
    public PageResult<SizeControlRuleEntity> pageQuery(SizeControlRuleQueryEntity sizeControlRuleQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(sizeControlRuleQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), sizeControlRuleQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                sizeControlRuleQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<SizeControlRuleEntity> pageResult = sizeControlRuleRepository.pageQuery(sizeControlRuleQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<SizeControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode) {
        return sizeControlRuleRepository.listByMaterialCodeAndProduceCode(materialCode, produceCode);
    }

    @Override
    public SizeControlRuleEntity getOne(String materialCode, String produceCode, String standard) {
        return sizeControlRuleRepository.getOne(materialCode, produceCode, standard);
    }

    public SizeControlRuleEntity getOneByProduce(String materialCode, String produce, String standard) {
        return sizeControlRuleRepository.getOneByProduce(materialCode, produce, standard);
    }
}
