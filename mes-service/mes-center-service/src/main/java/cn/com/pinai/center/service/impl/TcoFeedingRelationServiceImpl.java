package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.TcoFeedingRelationEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingRelationQueryEntity;
import cn.com.pinai.center.constant.TcoFeedingRelationResponseCode;
import cn.com.pinai.center.repository.TcoFeedingRelationRepository;
import cn.com.pinai.center.service.TcoFeedingRelationService;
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
 * TCO料号型号关联impl
 *
 * @author ljzhong
 * @date 2022/09/29
 */
@Service
public class TcoFeedingRelationServiceImpl implements TcoFeedingRelationService {

    @Resource
    private TcoFeedingRelationRepository feedingRepository;

    @Resource
    private UserFeign userFeign;

    @Override
    public void add(TcoFeedingRelationEntity tcoFeedingEntity) {
        TcoFeedingRelationEntity feedingRelationEntity = feedingRepository.getEntityByMaterialCode(tcoFeedingEntity.getMaterialCode());
        Assert.isNull(feedingRelationEntity, TcoFeedingRelationResponseCode.MATERIAL_CODE_EXIST, tcoFeedingEntity.getMaterialCode());
        feedingRepository.add(tcoFeedingEntity);
    }

    @Override
    public void edit(TcoFeedingRelationEntity tcoFeddingEntity) {
        feedingRepository.edit(tcoFeddingEntity);
    }

    @Override
    public boolean delete(String materialCode) {
        return feedingRepository.delete(materialCode);
    }

    @Override
    public PageResult<TcoFeedingRelationEntity> pageQuery(TcoFeedingRelationQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(tcoFeedingQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), tcoFeedingQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                tcoFeedingQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TcoFeedingRelationEntity> pageResult = feedingRepository.pageQuery(tcoFeedingQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<TcoFeedingRelationEntity> getFeedingList(TcoFeedingRelationQueryEntity queryEntity) {
        return feedingRepository.list(queryEntity);
    }

    @Override
    public TcoFeedingRelationEntity getEntityByMaterialCode(String materialCode) {
        return feedingRepository.getEntityByMaterialCode(materialCode);
    }

}
