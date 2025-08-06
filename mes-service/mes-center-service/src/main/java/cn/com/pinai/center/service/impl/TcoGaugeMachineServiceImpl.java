package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeMachineEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeMachineQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.converter.TcoGaugeMachineConverter;
import cn.com.pinai.center.repository.GaugeRepository;
import cn.com.pinai.center.repository.MachineTypeRepository;
import cn.com.pinai.center.repository.TcoGaugeMachineRepository;
import cn.com.pinai.center.service.TcoGaugeMachineService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.excel.ExcelImportTcoGaugeMachine;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author ljz
 * @description TCO治具与机种关联service接口实现类
 * @date 2024/11/18
 */
@Service
public class TcoGaugeMachineServiceImpl implements TcoGaugeMachineService {
    @Resource
    private TcoGaugeMachineRepository repository;
    @Resource
    private GaugeRepository gaugeRepository;
    @Resource
    private MachineTypeRepository machineTypeRepository;
    @Resource
    private TcoGaugeMachineConverter converter;
    @Resource
    private UserFeign userFeign;

    @Override
    public boolean add(TcoGaugeMachineEntity entity) {
        GaugeEntity gaugeEntity = gaugeRepository.getEntityByGaugeCode(entity.getGaugeCode());
        Assert.notNull(gaugeEntity, GaugeResponseCode.GAUGE_NOT_EXISTED, entity.getGaugeCode());
        // 验证重复
        TcoGaugeMachineEntity existEntity = repository.getOne(entity.getGaugeCode(), entity.getMachineTypeName());
        Assert.isNull(existEntity, BasicDataResponseCode.TCO_GAUGE_MACHINE_EXIST);
        entity.setGaugeName(gaugeEntity.getGaugeName());
        return repository.add(entity);
    }

    @Override
    public boolean edit(TcoGaugeMachineEntity entity) {
        return repository.edit(entity);
    }

    @Override
    public boolean delete(String id) {
        return repository.delete(id);
    }

    @Override
    public PageResult<TcoGaugeMachineEntity> pageQuery(TcoGaugeMachineQueryEntity queryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TcoGaugeMachineEntity> pageResult = repository.pageQuery(queryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<TcoGaugeMachineEntity> listByGaugeCode(String gaugeCode) {
        return repository.listByGaugeCode(gaugeCode);
    }

    @Override
    public Response importSave(ExcelImportTcoGaugeMachine entity) {
        Integer importType = entity.getImportType();
        TcoGaugeMachineEntity tcoGaugeMachineEntity = converter.excelToEntity(entity);
        tcoGaugeMachineEntity.setCreateUser(TokenHelper.getUserId());
        tcoGaugeMachineEntity.setUpdateUser(TokenHelper.getUserId());
        TcoGaugeMachineEntity oldEntity = repository.getOne(tcoGaugeMachineEntity.getGaugeCode(), tcoGaugeMachineEntity.getMachineTypeName());

        MachineTypeEntity machineType = machineTypeRepository.getEntityByMachineTypeName(entity.getMachineTypeName());
        GaugeEntity gaugeEntity = gaugeRepository.getEntityByGaugeCode(entity.getGaugeCode());
        if(ObjectUtil.isNull(gaugeEntity)){
            return Response.fail(GaugeResponseCode.GAUGE_NOT_EXISTED, entity.getGaugeCode());
        }
        if (ObjectUtil.isNull(machineType)){
            return Response.fail(BasicDataResponseCode.MACHINE_TYPE_IS_NULL, entity.getMachineTypeName());
        }
        tcoGaugeMachineEntity.setGaugeName(gaugeEntity.getGaugeName());


        //覆盖:存在原数据且未审核则直接修改、不可追加新数据
        if (importType.equals(ImportTypeEnum.OVERRIDE.getType())) {
            if(ObjectUtil.isNotNull(oldEntity)){
                repository.edit(oldEntity);
            }else{

                repository.add(tcoGaugeMachineEntity);
            }
        }

        //追加：存在原数据直接略过、不存在直接添加
        if (importType.equals(ImportTypeEnum.APPEND.getType())) {
            if(ObjectUtil.isNotNull(oldEntity)){
                return Response.fail(BasicDataResponseCode.TCO_GAUGE_MACHINE_EXIST);
            }
            repository.add(tcoGaugeMachineEntity);
        }
        return Response.OK_VOID;
    }
}
