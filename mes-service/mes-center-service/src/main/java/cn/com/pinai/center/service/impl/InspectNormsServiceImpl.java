package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.InspectNormsQueryReq;
import cn.com.pinai.center.bean.api.resp.InspectNormsOutput;
import cn.com.pinai.center.bean.entity.InspectItemEntity;
import cn.com.pinai.center.bean.entity.InspectNormsEntity;
import cn.com.pinai.center.bean.entity.InspectNormsQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.converter.InspectNormsConverter;
import cn.com.pinai.center.repository.InspectItemRepository;
import cn.com.pinai.center.repository.InspectNormsRepository;
import cn.com.pinai.center.service.InspectNormsService;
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

/**
* <p>
* 检验规格 服务实现类
* </p>
*
* @author pinai
* @since 2024-05-21 15:34:44
*/
@Service
public class InspectNormsServiceImpl implements InspectNormsService {

    @Resource
    private InspectNormsRepository inspectNormsRepository;

    @Resource
    private InspectItemRepository inspectItemRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private InspectNormsConverter inspectNormsConverter;

    @Override
    public void add(InspectNormsEntity inspectNormsEntity) {
        InspectItemEntity inspectItemEntity = inspectItemRepository.getByCode(inspectNormsEntity.getInspectCode());
        Assert.notNull(inspectItemEntity, BasicDataResponseCode.INSPECT_ITEM_NOT_EXIST, inspectNormsEntity.getInspectCode());
        inspectNormsEntity.setInspectName(inspectItemEntity.getInspectName());
        inspectNormsRepository.add(inspectNormsEntity);
    }

    @Override
    public void edit(InspectNormsEntity inspectNormsEntity) {
        inspectNormsRepository.edit(inspectNormsEntity);
    }

    @Override
    public PageResult<InspectNormsEntity> pageQuery(InspectNormsQueryEntity inspectNormsQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(inspectNormsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), inspectNormsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                inspectNormsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<InspectNormsEntity> pageResult = inspectNormsRepository.pageQuery(inspectNormsQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public Boolean deleteById(Long id) {
        return inspectNormsRepository.deleteById(id);
    }

    @Override
    public List<InspectNormsOutput> getNorms(InspectNormsQueryReq inspectNormsQueryReq) {
        return inspectNormsConverter.entitiesToOutList(inspectNormsRepository.getNorms(inspectNormsQueryReq));
    }
}