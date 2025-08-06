package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.resp.InspectItemOutput;
import cn.com.pinai.center.bean.entity.InspectItemEntity;
import cn.com.pinai.center.bean.entity.InspectItemQueryEntity;
import cn.com.pinai.center.converter.InspectItemConverter;
import cn.com.pinai.center.repository.InspectItemRepository;
import cn.com.pinai.center.service.InspectItemService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
* <p>
* 检验项 服务实现类
* </p>
*
* @author pinai
* @since 2024-05-17 08:53:54
*/
@Service
public class InspectItemServiceImpl implements InspectItemService {

    @Resource
    private InspectItemRepository inspectItemRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private IdGenerator idGenerator;

    @Resource
    private InspectItemConverter inspectItemConverter;

    @Override
    public void add(InspectItemEntity inspectItemEntity) {
        // TODO:校验重复、生成序列号
        inspectItemEntity.setInspectCode(idGenerator.generateInspectCode());
        inspectItemRepository.add(inspectItemEntity);
    }

    @Override
    public void edit(InspectItemEntity inspectItemEntity) {
        inspectItemRepository.edit(inspectItemEntity);
    }

    @Override
    public PageResult<InspectItemEntity> pageQuery(InspectItemQueryEntity inspectItemQueryEntity, PageQueryEntity
    pageQueryEntity) {
        if (StrUtil.isNotBlank(inspectItemQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), inspectItemQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                inspectItemQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<InspectItemEntity> pageResult = inspectItemRepository.pageQuery(inspectItemQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<InspectItemOutput> getAllInspectItem() {
        InspectItemQueryEntity inspectItemQueryEntity = new InspectItemQueryEntity();
        return inspectItemConverter.entitiesToOutList(inspectItemRepository.list(inspectItemQueryEntity));
    }

    @Override
    public Boolean deleteById(Long id) {
        return inspectItemRepository.deleteById(id);
    }
}