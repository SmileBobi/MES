package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.FactoryLabelEntity;
import cn.com.pinai.center.bean.entity.FactoryLabelQueryEntity;
import cn.com.pinai.center.repository.FactoryLabelRepository;
import cn.com.pinai.center.service.FactoryLabelService;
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

@Service
public class FactoryLabelServiceImpl implements FactoryLabelService {

    @Resource
    private FactoryLabelRepository factoryLabelRepository;
    @Resource
    private UserFeign userFeign;

    @Override
    public void add(FactoryLabelEntity factoryLabelEntity) {
        factoryLabelRepository.add(factoryLabelEntity);
    }

    @Override
    public PageResult<FactoryLabelEntity> pageQuery(FactoryLabelQueryEntity factoryLabelQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(factoryLabelQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), factoryLabelQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                factoryLabelQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<FactoryLabelEntity> pageResult = factoryLabelRepository.pageQuery(factoryLabelQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public FactoryLabelEntity geOneByFactoryCode(String factoryCode) {
        return factoryLabelRepository.geOneByFactoryCode(factoryCode);
    }

    @Override
    public boolean delete(String packageCode) {
        return factoryLabelRepository.delete(packageCode);
    }
}
