package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialQueryEntity;
import cn.com.pinai.center.repository.ShutdownCleanMaterialRepository;
import cn.com.pinai.center.repository.TcoFeedingConfirmRepository;
import cn.com.pinai.center.service.ShutdownCleanMaterialService;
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
public class ShutdownCleanMaterialServiceImpl implements ShutdownCleanMaterialService {

    @Resource
    private ShutdownCleanMaterialRepository shutdownCleanMaterialRepository;
    @Resource
    private TcoFeedingConfirmRepository tcoFeedingConfirmRepository;
    @Resource
    private TcoFeedingService tcoFeedingService;
    @Resource
    private UserFeign userFeign;

    @Override
    public void add(ShutdownCleanMaterialEntity shutdownCleanMaterialEntity) {
        shutdownCleanMaterialRepository.add(shutdownCleanMaterialEntity);
    }

    @Override
    public void edit(ShutdownCleanMaterialEntity shutdownCleanMaterialEntity) {
        shutdownCleanMaterialRepository.edit(shutdownCleanMaterialEntity);
    }

    @Override
    public boolean delete(String id) {
        return shutdownCleanMaterialRepository.delete(id);
    }

    @Override
    public PageResult<ShutdownCleanMaterialEntity> pageQuery(ShutdownCleanMaterialQueryEntity shutdownCleanMaterialQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(shutdownCleanMaterialQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), shutdownCleanMaterialQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                shutdownCleanMaterialQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<ShutdownCleanMaterialEntity> pageResult = shutdownCleanMaterialRepository.pageQuery(shutdownCleanMaterialQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public ShutdownCleanMaterialEntity getOneById(Integer feedingId) {
        return shutdownCleanMaterialRepository.getOneById(feedingId);
    }

    @Override
    public List<ShutdownCleanMaterialEntity> listByDates(Date startDate, Date endDate, String productionLineId, String finishedProductMaterialCode, String shipmentItemNo) {
        return shutdownCleanMaterialRepository.listByDates(startDate, endDate, productionLineId, finishedProductMaterialCode, shipmentItemNo);
    }
}
