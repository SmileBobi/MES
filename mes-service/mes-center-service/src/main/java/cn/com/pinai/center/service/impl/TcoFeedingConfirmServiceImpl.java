package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.TcoFeedingConfirmEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingConfirmQueryEntity;
import cn.com.pinai.center.constant.DailyStatisticsResponseCode;
import cn.com.pinai.center.constant.TcoFeedingRelationResponseCode;
import cn.com.pinai.center.repository.TcoFeedingConfirmRepository;
import cn.com.pinai.center.service.TcoFeedingConfirmService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ConfirmStatusEnum;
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
 * TCO投料服务impl
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Service
public class TcoFeedingConfirmServiceImpl implements TcoFeedingConfirmService {

    @Resource
    private TcoFeedingConfirmRepository feedingRepository;

    @Resource
    private UserFeign userFeign;

    @Override
    public void add(TcoFeedingConfirmEntity tcoFeedingEntity) {
        feedingRepository.add(tcoFeedingEntity);
    }


    @Override
    public boolean delete(String id) {
        TcoFeedingConfirmEntity entity = feedingRepository.getOne(id);
        Assert.notEquals(entity.getConfirmStatus(), ConfirmStatusEnum.SUCCEED.getStatus(),
                TcoFeedingRelationResponseCode.FEEDING_ERROR_CONFIRM_NOT_DELETE, id);
        return feedingRepository.delete(id);
    }

    @Override
    public PageResult<TcoFeedingConfirmEntity> pageQuery(TcoFeedingConfirmQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(tcoFeedingQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), tcoFeedingQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                tcoFeedingQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TcoFeedingConfirmEntity> pageResult = feedingRepository.pageQuery(tcoFeedingQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<TcoFeedingConfirmEntity> getFeedingList(TcoFeedingConfirmQueryEntity queryEntity) {
        return feedingRepository.list(queryEntity);
    }

    @Override
    public boolean confirm(String id) {
        TcoFeedingConfirmEntity entity = feedingRepository.getOne(id);
        Assert.notNull(entity, DailyStatisticsResponseCode.PRODUCTION_ERROR_NOT_EXISTED, id);
        Assert.notEquals(entity.getConfirmStatus(), ConfirmStatusEnum.SUCCEED.getStatus(),
                TcoFeedingRelationResponseCode.FEEDING_ERROR_CONFIRM, id);
        return feedingRepository.confirm(id);
    }

    @Override
    public boolean addPrintQuantity(Integer feedingId, Integer count) {
        return feedingRepository.addPrintQuantity(feedingId, count);
    }

    @Override
    public TcoFeedingConfirmEntity getOneById(Integer feedingId) {
        return feedingRepository.getOneById(feedingId);
    }

    @Override
    public TcoFeedingConfirmEntity getLastByFeedingId(Integer feedingId) {
        return feedingRepository.getLastByFeedingId(feedingId);
    }

    @Override
    public TcoFeedingConfirmEntity getOneByCondition(String productionLineId, String finishedProductMaterialCode, String shipmentItemNo) {
        return feedingRepository.getOneByCondition(productionLineId, finishedProductMaterialCode, shipmentItemNo);
    }
}
