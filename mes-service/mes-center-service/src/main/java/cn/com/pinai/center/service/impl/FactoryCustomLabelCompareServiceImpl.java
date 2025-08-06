package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareEntity;
import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareQueryEntity;
import cn.com.pinai.center.repository.FactoryCustomLabelCompareRepository;
import cn.com.pinai.center.service.FactoryCustomLabelCompareService;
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
public class FactoryCustomLabelCompareServiceImpl implements FactoryCustomLabelCompareService {

    @Resource
    private FactoryCustomLabelCompareRepository repository;

    @Resource
    private UserFeign userFeign;

    @Override
    public void add(FactoryCustomLabelCompareEntity entity) {
        repository.add(entity);
    }

    @Override
    public void edit(FactoryCustomLabelCompareEntity entity) {
        repository.edit(entity);
    }

    @Override
    public boolean delete(String batchCode) {
        return repository.delete(batchCode);
    }

    @Override
    public PageResult<FactoryCustomLabelCompareEntity> pageQuery(FactoryCustomLabelCompareQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<FactoryCustomLabelCompareEntity> pageResult = repository.pageQuery(queryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<FactoryCustomLabelCompareEntity> getLabelCompareList(FactoryCustomLabelCompareQueryEntity queryEntity) {
        return repository.list(queryEntity);
    }

}
