package cn.com.pinai.center.service.impl;


import cn.com.pinai.center.bean.entity.CustomEntity;
import cn.com.pinai.center.bean.entity.CustomLabelCodeRuleEntity;
import cn.com.pinai.center.bean.entity.CustomLabelCodeRuleQueryEntity;
import cn.com.pinai.center.constant.DailyStatisticsResponseCode;
import cn.com.pinai.center.constant.MesLabelResponseCode;
import cn.com.pinai.center.converter.CustomLabelCodeRuleConverter;
import cn.com.pinai.center.repository.CustomLabelCodeRuleRepository;
import cn.com.pinai.center.service.CustomLabelCodeRuleService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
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
public class CustomLabelCodeRuleServiceImpl implements CustomLabelCodeRuleService {

    @Resource
    private CustomLabelCodeRuleRepository customLabelCodeRuleRepository;

    @Resource
    private CustomLabelCodeRuleConverter customLabelCodeRuleConverter;

    @Resource
    private UserFeign userFeign;
    @Resource
    private IdGenerator idGenerator;

    @Override
    public void add(CustomLabelCodeRuleEntity customLabelCodeRuleEntity) {
        customLabelCodeRuleRepository.add(customLabelCodeRuleEntity);
    }

    @Override
    public void edit(CustomLabelCodeRuleEntity customLabelCodeRuleEntity) {
        customLabelCodeRuleRepository.edit(customLabelCodeRuleEntity);
    }

    @Override
    public PageResult<CustomLabelCodeRuleEntity> pageQuery(CustomLabelCodeRuleQueryEntity CustomLabelCodeRuleQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(CustomLabelCodeRuleQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), CustomLabelCodeRuleQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                CustomLabelCodeRuleQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<CustomLabelCodeRuleEntity> pageResult = customLabelCodeRuleRepository.pageQuery(CustomLabelCodeRuleQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }


    @Override
    public void delete(String customLabelCode) {
        CustomLabelCodeRuleEntity entity = customLabelCodeRuleRepository.getOneByCustomLabelCode(customLabelCode);
        Assert.notNull(entity, MesLabelResponseCode.CUSTOM_LABEL_CODE_RULE_ID_NOT_EXISTS, customLabelCode);
        customLabelCodeRuleRepository.delete(customLabelCode);
    }



}
