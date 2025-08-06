package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.center.bean.entity.SerialNumberRuleEntity;
import cn.com.pinai.center.bean.entity.SerialNumberRuleQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.enums.EncodingTypeEnum;
import cn.com.pinai.center.repository.MaterialRepository;
import cn.com.pinai.center.repository.SerialNumberRuleRepository;
import cn.com.pinai.center.service.SerialNumberRuleService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 序列号编码规则表 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2023-05-25 17:26:41
 */
@Service
@Slf4j
public class SerialNumberRuleServiceImpl implements SerialNumberRuleService {

    @Resource
    private SerialNumberRuleRepository serialNumberRuleRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private MaterialRepository materialRepository;

    @Override
    public void add(SerialNumberRuleEntity serialNumberRuleEntity) {
        String materialCode = serialNumberRuleEntity.getMaterialCode();
        MaterialEntity materialEntity = materialRepository.getByCode(materialCode);
        Assert.isFalse(ObjectUtil.isNull(materialEntity), BasicDataResponseCode.MATERIAL_STATUS_FAIL, materialCode);
        serialNumberRuleEntity.setMaterialName(materialEntity.getName());
        //校验序列号规则是否重复
        SerialNumberRuleEntity entity = serialNumberRuleRepository.getByMaterialCode(serialNumberRuleEntity.getMaterialCode());
        Assert.isNull(entity, BasicDataResponseCode.SERIAL_NUMBER_RULE_IS_EXIST, serialNumberRuleEntity.getMaterialCode());
        serialNumberRuleRepository.add(serialNumberRuleEntity);
    }

    @Override
    public void edit(SerialNumberRuleEntity serialNumberRuleEntity) {
        serialNumberRuleRepository.edit(serialNumberRuleEntity);
    }

    @Override
    public PageResult<SerialNumberRuleEntity> pageQuery(SerialNumberRuleQueryEntity serialNumberRuleQueryEntity, PageQueryEntity
            pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(serialNumberRuleQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), serialNumberRuleQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                serialNumberRuleQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            } else {
                List<String> isNotExist = new ArrayList();
                isNotExist.add("0000000");
                serialNumberRuleQueryEntity.setUserIds(isNotExist);
            }
        }
        PageResult<SerialNumberRuleEntity> pageResult = serialNumberRuleRepository.pageQuery(serialNumberRuleQueryEntity, pageQueryEntity);
        for (SerialNumberRuleEntity entity : pageResult.getData()) {
            entity.setEncodingTypeDesc(EncodingTypeEnum.getEnumByType(entity.getEncodingType()).getDesc());
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public void delete(Integer id) {
        serialNumberRuleRepository.delete(id);
    }

    @Override
    public List<SerialNumberRuleEntity> listQuery(SerialNumberRuleQueryEntity serialNumberRuleQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(serialNumberRuleQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), serialNumberRuleQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                serialNumberRuleQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<SerialNumberRuleEntity> data = serialNumberRuleRepository.list(serialNumberRuleQueryEntity);
        for (SerialNumberRuleEntity entity : data) {
            entity.setEncodingTypeDesc(EncodingTypeEnum.getEnumByType(entity.getEncodingType()).getDesc());
        }
        InjectRelation.inject(data);
        return data;
    }

    @Override
    public SerialNumberRuleEntity getByMaterialCode(String materialCode) {
        return serialNumberRuleRepository.getByMaterialCode(materialCode);
    }
}
