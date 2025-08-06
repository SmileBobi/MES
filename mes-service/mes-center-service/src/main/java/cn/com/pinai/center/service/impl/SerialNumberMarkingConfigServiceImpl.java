package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigQueryEntity;
import cn.com.pinai.center.constant.SerialNumberResponseCode;
import cn.com.pinai.center.repository.SerialNumberMarkingConfigRepository;
import cn.com.pinai.center.service.SerialNumberMarkingConfigService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 喷码配置表 服务实现类
 * </p>
 *
 * @author ljzhong
 */
@Service
@Slf4j
public class SerialNumberMarkingConfigServiceImpl implements SerialNumberMarkingConfigService {

    @Resource
    private SerialNumberMarkingConfigRepository repository;
    @Resource
    private UserFeign userFeign;


    @Override
    public boolean add(SerialNumberMarkingConfigEntity entity) {
        SerialNumberMarkingConfigEntity oneByMaterialCode = repository.getOneByMaterialCode(entity.getMaterialCode());
        Assert.isNull(oneByMaterialCode, SerialNumberResponseCode.MATERIAL_CONFIG_IS_EXIST, entity.getMaterialCode());
        return repository.add(entity);
    }

    @Override
    public boolean edit(SerialNumberMarkingConfigEntity entity) {
        return repository.edit(entity);
    }

    @Override
    public boolean delete(Long id) {
        return repository.delete(id);
    }

    @Override
    public PageResult<SerialNumberMarkingConfigEntity> pageQuery(SerialNumberMarkingConfigQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            } else {
                List<String> isNotExist = new ArrayList();
                isNotExist.add("0000000");
                queryEntity.setUserIds(isNotExist);
            }
        }
        PageResult<SerialNumberMarkingConfigEntity> pageResult = repository.pageQuery(queryEntity, pageQueryEntity);
//        for (SerialNumberMarkingConfigEntity markingEntity : pageResult.getData()) {
//            markingEntity.setStatusDesc(IsEffectiveStatusEnum.getEnumByType(markingEntity.getStatus()).getDesc());
//        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<SerialNumberMarkingConfigEntity> listQuery(SerialNumberMarkingConfigQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<SerialNumberMarkingConfigEntity> data = repository.list(queryEntity);
//        for (SerialNumberMarkingConfigEntity markingEntity : data) {
//            markingEntity.setStatusDesc(IsEffectiveStatusEnum.getEnumByType(markingEntity.getStatus()).getDesc());
//        }
        InjectRelation.inject(data);
        return data;
    }

}
