package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.MaterialModelComparisonEntity;
import cn.com.pinai.center.bean.entity.TcoInsideFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoInsideFeedingQueryEntity;
import cn.com.pinai.center.constant.DailyStatisticsResponseCode;
import cn.com.pinai.center.constant.TcoFeedingRelationResponseCode;
import cn.com.pinai.center.repository.TcoInsideFeedingRepository;
import cn.com.pinai.center.service.MaterialModelComparisonService;
import cn.com.pinai.center.service.TcoInsideFeedingService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ConfirmStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * TCO投料服务impl
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Service
public class TcoInsideFeedingServiceImpl implements TcoInsideFeedingService {

    @Resource
    private TcoInsideFeedingRepository tcoInsideFeedingRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private MaterialModelComparisonService materialModelComparisonService;

    @Override
    public void add(TcoInsideFeedingEntity tcoFeedingEntity) {
        tcoFeedingEntity.setAddTime(new Date());
        // 判断原材料批次号的长度是否超过规定的长度
        MaterialModelComparisonEntity entity = materialModelComparisonService.detail(tcoFeedingEntity.getShipmentItemNo());
        if (ObjectUtil.isNotNull(entity) && ObjectUtil.isNotNull(entity.getLength())) {
            Assert.isFalse(tcoFeedingEntity.getMaterialCode().length() > entity.getLength(), TcoFeedingRelationResponseCode.LENGTH_LIMIT, entity.getLength());
        }
        tcoInsideFeedingRepository.add(tcoFeedingEntity);
    }

    @Override
    public void edit(TcoInsideFeedingEntity tcoFeedingEntity) {
        tcoInsideFeedingRepository.edit(tcoFeedingEntity);
    }

    @Override
    public boolean delete(String id) {
        TcoInsideFeedingEntity entity = tcoInsideFeedingRepository.getOne(id);
        Assert.notEquals(entity.getConfirmStatus(), ConfirmStatusEnum.SUCCEED.getStatus(),
                TcoFeedingRelationResponseCode.FEEDING_ERROR_CONFIRM_NOT_DELETE, id);
        return tcoInsideFeedingRepository.delete(id);
    }

    @Override
    public PageResult<TcoInsideFeedingEntity> pageQuery(TcoInsideFeedingQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(tcoFeedingQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), tcoFeedingQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                tcoFeedingQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TcoInsideFeedingEntity> pageResult = tcoInsideFeedingRepository.pageQuery(tcoFeedingQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<TcoInsideFeedingEntity> getFeedingList(TcoInsideFeedingQueryEntity queryEntity) {
        return tcoInsideFeedingRepository.list(queryEntity);
    }

    @Override
    public boolean confirm(String id) {
        TcoInsideFeedingEntity entity = tcoInsideFeedingRepository.getOne(id);
        Assert.notNull(entity, DailyStatisticsResponseCode.PRODUCTION_ERROR_NOT_EXISTED, id);
        Assert.notEquals(entity.getConfirmStatus(), ConfirmStatusEnum.SUCCEED.getStatus(),
                TcoFeedingRelationResponseCode.FEEDING_ERROR_CONFIRM, id);
        return tcoInsideFeedingRepository.confirm(id);
    }
}
