package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.CodeCheckEntity;
import cn.com.pinai.center.bean.entity.CodeCheckQueryEntity;
import cn.com.pinai.center.bean.entity.FactoryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.CodeCheckResponseCode;
import cn.com.pinai.center.constant.EquipmentResponseCode;
import cn.com.pinai.center.repository.CodeCheckRepository;
import cn.com.pinai.center.service.CodeCheckService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
* <p>
* 喷码校验表 服务实现类
* </p>
*
* @author pinai
* @since 2025-04-19 08:26:19
*/
@Service
public class CodeCheckServiceImpl implements CodeCheckService {

    @Resource
    private CodeCheckRepository codeCheckRepository;
    @Resource
    private UserFeign userFeign;
    @Override
    public void add(CodeCheckEntity codeCheckEntity) {
        // 料号校验重复
        CodeCheckEntity byMaterialCode = codeCheckRepository.getByMaterialCode(codeCheckEntity.getMaterialCode());
        Assert.isNull(byMaterialCode, CodeCheckResponseCode.MATERIAL_CODE_EXIST, codeCheckEntity.getMaterialCode());
        codeCheckRepository.add(codeCheckEntity);
    }

    @Override
    public void edit(CodeCheckEntity codeCheckEntity) {
        codeCheckRepository.edit(codeCheckEntity);
    }

    @Override
    public PageResult<CodeCheckEntity> pageQuery(CodeCheckQueryEntity codeCheckQueryEntity, PageQueryEntity
    pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(codeCheckQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), codeCheckQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                codeCheckQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            } else {
                List<String> isNotExist = new ArrayList();
                isNotExist.add("0000000");
                codeCheckQueryEntity.setUserIds(isNotExist);
            }
        }
        PageResult<CodeCheckEntity> result = codeCheckRepository.pageQuery(codeCheckQueryEntity, pageQueryEntity);
        InjectRelation.inject(result);
        return result;
    }

}