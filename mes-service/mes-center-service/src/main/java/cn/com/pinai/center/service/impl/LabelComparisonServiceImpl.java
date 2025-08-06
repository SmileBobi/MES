package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.LabelComparisonEntity;
import cn.com.pinai.center.bean.entity.LabelComparisonQueryEntity;
import cn.com.pinai.center.repository.LabelComparisonRepository;
import cn.com.pinai.center.service.LabelComparisonService;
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
public class LabelComparisonServiceImpl implements LabelComparisonService {

    @Resource
    private LabelComparisonRepository labelComparisonRepository;

    @Resource
    private UserFeign userFeign;



    @Override
    public PageResult<LabelComparisonEntity> pageQuery(LabelComparisonQueryEntity LabelComparisonQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(LabelComparisonQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), LabelComparisonQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                LabelComparisonQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<LabelComparisonEntity> pageResult = labelComparisonRepository.pageQuery(LabelComparisonQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public boolean add(LabelComparisonEntity labelComparisonEntity) {
        return labelComparisonRepository.add(labelComparisonEntity);
    }


}
