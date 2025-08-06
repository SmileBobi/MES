package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.SolderPadMaterialPointEntity;
import cn.com.pinai.center.bean.entity.SolderPadMaterialPointQueryEntity;
import cn.com.pinai.center.repository.SolderPadMaterialPointRepository;
import cn.com.pinai.center.service.SolderPadMaterialPointService;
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
 * 序列号点位报工表服务impl
 *
 * @author ljzhong
 */
@Service
public class SolderPadMaterialPointServiceImpl implements SolderPadMaterialPointService {

    @Resource
    private SolderPadMaterialPointRepository solderPadMaterialPointRepository;
    @Resource
    private UserFeign userFeign;

    @Override
    public boolean add(SolderPadMaterialPointEntity SolderPadMaterialPointEntity) {
        return solderPadMaterialPointRepository.add(SolderPadMaterialPointEntity);
    }

    @Override
    public PageResult<SolderPadMaterialPointEntity> pageQuery(SolderPadMaterialPointQueryEntity solderPadMaterialPointQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(solderPadMaterialPointQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), solderPadMaterialPointQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                solderPadMaterialPointQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<SolderPadMaterialPointEntity> pageResult = solderPadMaterialPointRepository.pageQuery(solderPadMaterialPointQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<SolderPadMaterialPointEntity> listPointByMaterialProductionCode(String materialProductionCode, String operationType) {
        return solderPadMaterialPointRepository.listPointByMaterialProductionCode(materialProductionCode, operationType);
    }
}
