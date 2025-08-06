package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordQueryEntity;
import cn.com.pinai.center.mapper.TcoFeedingPrintRecordMapper;
import cn.com.pinai.center.repository.TcoFeedingPrintRecordRepository;
import cn.com.pinai.center.service.TcoFeedingPrintRecordService;
import cn.com.pinai.center.service.TcoFeedingService;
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
 * TCO投料服务impl
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Service
public class TcoFeedingPrintRecordServiceImpl implements TcoFeedingPrintRecordService {

    @Resource
    private TcoFeedingPrintRecordRepository feedingRepository;
    @Resource
    private UserFeign userFeign;
    @Resource
    private TcoFeedingService tcoFeedingService;
    @Resource
    private TcoFeedingPrintRecordMapper feedingPrintRecordMapper;


    @Override
    public void add(TcoFeedingPrintRecordEntity tcoFeedingEntity) {
        feedingRepository.add(tcoFeedingEntity);
    }

    @Override
    public void edit(TcoFeedingPrintRecordEntity tcoFeedingEntity) {
        feedingRepository.edit(tcoFeedingEntity);
    }

    @Override
    public boolean delete(String id) {
        TcoFeedingPrintRecordEntity entity = feedingRepository.getOne(id);
        return feedingRepository.delete(id);
    }

    @Override
    public PageResult<TcoFeedingPrintRecordEntity> pageQuery(TcoFeedingPrintRecordQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(tcoFeedingQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), tcoFeedingQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                tcoFeedingQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TcoFeedingPrintRecordEntity> pageResult = feedingRepository.pageQuery(tcoFeedingQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public TcoFeedingPrintRecordEntity getOne(String id) {
        return feedingRepository.getOne(id);
    }

    @Override
    public boolean incrementNumber(String id) {
        return feedingRepository.incrementNumber(id);
    }

    @Override
    public Integer getDeductionOfRemainingQuantityByFeedingId(Integer feedingId, Integer id) {
        return feedingPrintRecordMapper.getDeductionOfRemainingQuantityByFeedingId(feedingId, id);
    }

    @Override
    public Integer getResidueCountByFeedingId(Integer feedingId) {
        return feedingPrintRecordMapper.getResidueCountByFeedingId(feedingId);
    }

    @Override
    public void updateByFeedingId(TcoFeedingEntity feedingEntity, Integer feedingId) {
        feedingRepository.updateByFeedingId(feedingEntity, feedingId);
    }

    @Override
    public TcoFeedingPrintRecordEntity getByQrCode(String qrCode) {
        return feedingRepository.getByQrCode(qrCode);
    }

    @Override
    public boolean updateSwingCount(TcoFeedingPrintRecordEntity entity) {
        return feedingRepository.updateSwingCount(entity);
    }

    @Override
    public boolean updateNgCount(TcoFeedingPrintRecordEntity entity) {
        return feedingRepository.updateNgCount(entity);
    }
}
