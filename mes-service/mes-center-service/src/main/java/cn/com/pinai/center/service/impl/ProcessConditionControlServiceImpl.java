package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.resp.ProcessConditionControlOutput;
import cn.com.pinai.center.bean.entity.InspectItemEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlQueryEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureEntity;
import cn.com.pinai.center.repository.ProcessConditionControlRepository;
import cn.com.pinai.center.repository.WorkProcedureRepository;
import cn.com.pinai.center.service.ProcessConditionControlService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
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

/**
* <p>
* 制程条件管制 服务实现类
* </p>
*
* @author pinai
* @since 2024-06-11 17:16:26
*/
@Service
public class ProcessConditionControlServiceImpl implements ProcessConditionControlService {

    @Resource
    private ProcessConditionControlRepository processConditionControlRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private WorkProcedureRepository workProcedureRepository;

    @Override
    public void add(ProcessConditionControlEntity processConditionControlEntity) {
        // TODO:校验重复、生成序列号
        WorkProcedureEntity byCode = workProcedureRepository.getByCode(processConditionControlEntity.getWorkProcedureCode());
        processConditionControlEntity.setWorkProcedureName(byCode.getName());
        processConditionControlRepository.add(processConditionControlEntity);
    }

    @Override
    public void edit(ProcessConditionControlEntity processConditionControlEntity) {
        processConditionControlRepository.edit(processConditionControlEntity);
    }

    @Override
    public PageResult<ProcessConditionControlEntity> pageQuery(ProcessConditionControlQueryEntity processConditionControlQueryEntity, PageQueryEntity
    pageQueryEntity) {
        if (StrUtil.isNotBlank(processConditionControlQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), processConditionControlQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                processConditionControlQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<ProcessConditionControlEntity> pageResult = processConditionControlRepository.pageQuery(processConditionControlQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public Boolean deleteById(Long id) {
        return processConditionControlRepository.deleteById(id);
    }

    @Override
    public List<ProcessConditionControlEntity> queryAllCheckData(String materialCode, String workProcedureCode) {
        return processConditionControlRepository.queryAllCheckData(materialCode,workProcedureCode);
    }
}