package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.MaterialPointEntity;
import cn.com.pinai.center.bean.entity.MaterialPointQueryEntity;
import cn.com.pinai.center.repository.MaterialPointRepository;
import cn.com.pinai.center.service.*;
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
public class MaterialPointServiceImpl implements MaterialPointService {

    @Resource
    private MaterialPointRepository materialPointRepository;
    @Resource
    private UserFeign userFeign;

    @Override
    public boolean add(MaterialPointEntity MaterialPointEntity) {
        return materialPointRepository.add(MaterialPointEntity);
    }

    @Override
    public PageResult<MaterialPointEntity> pageQuery(MaterialPointQueryEntity MaterialPointQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(MaterialPointQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), MaterialPointQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                MaterialPointQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<MaterialPointEntity> pageResult = materialPointRepository.pageQuery(MaterialPointQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<MaterialPointEntity> listPointByMaterialProductionCode(String materialProductionCode, String operationType) {
        return materialPointRepository.listPointByMaterialProductionCode(materialProductionCode, operationType);
    }
}
