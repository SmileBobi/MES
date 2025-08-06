package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.resp.CustomOutInfo;
import cn.com.pinai.center.bean.entity.CustomEntity;
import cn.com.pinai.center.bean.entity.CustomImportEntity;
import cn.com.pinai.center.bean.entity.CustomQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.DailyStatisticsResponseCode;
import cn.com.pinai.center.constant.MesLabelResponseCode;
import cn.com.pinai.center.converter.CustomConverter;
import cn.com.pinai.center.repository.CustomRepository;
import cn.com.pinai.center.repository.MesCustomMaterialComparisonRepository;
import cn.com.pinai.center.service.CustomService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomServiceImpl implements CustomService {

    @Resource
    private CustomRepository customRepository;

    @Resource
    private CustomConverter customConverter;

    @Resource
    private MesCustomMaterialComparisonRepository customMaterialComparisonRepository;
    @Resource
    private UserFeign userFeign;
    @Resource
    private IdGenerator idGenerator;

    @Override
    public void add(CustomEntity customEntity) {
        // 校验当前客户编码是否已存在
        CustomEntity customRepositoryOne = customRepository.getOneByCustomId(customEntity.getCustomId());
        Assert.isNull(customRepositoryOne, MesLabelResponseCode.CUSTOM_ID_EXISTS, customEntity.getCustomId());
        customEntity.setCode(idGenerator.generateCustomCode());
        customRepository.add(customEntity);
    }

    @Override
    public void edit(CustomEntity customEntity) {
        // 校验重复
        CustomEntity entity = customRepository.getOneByCustomId(customEntity.getCustomId());
        Assert.isNull(entity, MesLabelResponseCode.CUSTOM_ID_EXISTS, customEntity.getCustomId());
        customRepository.edit(customEntity);
    }

    @Override
    public PageResult<CustomEntity> pageQuery(CustomQueryEntity customQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(customQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), customQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                customQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<CustomEntity> pageResult = customRepository.pageQuery(customQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<CustomOutInfo> customQueryAll() {
        return customConverter.entitiesToOutList(customRepository.customQueryAll());
    }

    @Override
    public void delete(String code) {
        CustomEntity entity = customRepository.getOne(code);
        Assert.notNull(entity, DailyStatisticsResponseCode.PRODUCTION_ERROR_NOT_EXISTED, code);
        Assert.notEquals(entity.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.PRODUCTION_ERROR_AUDITED, code);
        // 该客户编码下是否有客户物料对照关系,有则无法删除
        Assert.isFalse(customMaterialComparisonRepository.CountByCustomId(entity.getCustomId()), MesLabelResponseCode.CUSTOM_NOT_DELETE, entity.getCustomId());
        customRepository.delete(code);
    }

    @Override
    public void audit(String code) {
        CustomEntity entity = customRepository.getOne(code);
        Assert.notNull(entity, DailyStatisticsResponseCode.PRODUCTION_ERROR_NOT_EXISTED, code);
        Assert.notEquals(entity.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.PRODUCTION_ERROR_AUDITED, code);
        customRepository.audit(code);
    }

    @Override
    public void cancelAudit(String code) {
        CustomEntity entity = customRepository.getOne(code);
        Assert.notNull(entity, DailyStatisticsResponseCode.PRODUCTION_ERROR_NOT_EXISTED, code);
        Assert.equals(entity.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.PRODUCTION_ERROR_AUDIT_CANCELED, code);
        // 该客户编码下是否有客户物料对照关系,有则无法删除
        Assert.isFalse(customMaterialComparisonRepository.CountByCustomId(entity.getCustomId()), MesLabelResponseCode.CUSTOM_NOT_CANCEL_AUDIT, entity.getCustomId());
        customRepository.cancelAudit(code);
    }

    @Override
    public Response importSave(CustomImportEntity entity) {
        Integer importType = entity.getImportType();
        CustomEntity customEntity = customRepository.getByCode(entity.getCode());

        //覆盖:存在原数据且未审核则直接修改、不可追加新数据
        if (importType.equals(ImportTypeEnum.OVERRIDE.getType())) {
            if (ObjectUtil.isNotNull(customEntity)) {
                if (CheckStatusType.CHECKED.equals(customEntity.getStatus())) {
                    return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_STATUS_SUCCESS, entity.getCode());
                }
                customRepository.editImport(entity);
            } else {
                return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_STATUS_FAIL, entity.getCode());
            }
        }

        //追加：存在原数据直接略过、不存在直接添加
        if (importType.equals(ImportTypeEnum.APPEND.getType())) {
            if (ObjectUtil.isNotNull(customEntity)) {
                return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_IS_EXISTED, entity.getCode());
            }
            customRepository.addImport(entity);
        }
        return Response.OK_VOID;
    }
}
