package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.ExaminationScopeEntity;
import cn.com.pinai.center.bean.entity.ExaminationScopeQueryEntity;
import cn.com.pinai.center.constant.UserExamResponseCode;
import cn.com.pinai.center.converter.ExaminationScopeConverter;
import cn.com.pinai.center.repository.ExaminationScopeRepository;
import cn.com.pinai.center.service.ExaminationScopeService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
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
public class ExaminationScopeServiceImpl implements ExaminationScopeService {

    @Resource
    private ExaminationScopeRepository repository;
    @Resource
    private ExaminationScopeConverter converter;
    @Resource
    private UserFeign userFeign;
    @Resource
    private IdGenerator idGenerator;

    @Override
    public boolean add(ExaminationScopeEntity entity) {
        // 验证重复
        ExaminationScopeEntity oldEntity = repository.getOneByScopeNameAndMachineTypeName(entity.getScopeName(), entity.getMachineTypeName());
        Assert.isNull(oldEntity, UserExamResponseCode.EXAMINATION_SCOPE_NAME_EXIST, entity.getMachineTypeName(), entity.getScopeName());
        entity.setScopeId(idGenerator.getExaminationScopeId());
        return repository.add(entity);
    }

    @Override
    public boolean edit(ExaminationScopeEntity entity) {
        ExaminationScopeEntity oldEntity = repository.ByScopeNameAndMachineTypeNameExcludeId(entity.getScopeName(), entity.getMachineTypeName(), entity.getScopeId());
        Assert.isNull(oldEntity, UserExamResponseCode.EXAMINATION_SCOPE_NAME_EXIST, entity.getScopeName());
        return repository.edit(entity);
    }

    @Override
    public boolean delete(String id) {
        return repository.delete(id);
    }

    @Override
    public PageResult<ExaminationScopeEntity> pageQuery(ExaminationScopeQueryEntity ExaminationScopeQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(ExaminationScopeQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), ExaminationScopeQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                ExaminationScopeQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<ExaminationScopeEntity> pageResult = repository.pageQuery(ExaminationScopeQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<ExaminationScopeEntity> listAll() {
        return repository.listAll();
    }

    @Override
    public List<ExaminationScopeEntity> listAllByMachineTypeName(String machineTypeName) {
        return repository.listAllByMachineTypeName(machineTypeName);
    }
}
