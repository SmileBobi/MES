package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.FixedAssetEntity;
import cn.com.pinai.center.bean.entity.FixedAssetQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.repository.FixedAssetRepository;
import cn.com.pinai.center.service.FixedAssetService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
* <p>
* 固定资产表 服务实现类
* </p>
*
* @author pinai
* @since 2023-12-26 16:19:01
*/
@Service
public class FixedAssetServiceImpl implements FixedAssetService {

    @Resource
    private FixedAssetRepository fixedAssetRepository;

    @Resource
    private UserFeign userFeign;

    @Override
    public void add(FixedAssetEntity fixedAssetEntity) {
        // TODO:校验重复、生成序列号
        fixedAssetRepository.add(fixedAssetEntity);
    }

    @Override
    public void edit(FixedAssetEntity fixedAssetEntity) {
        fixedAssetRepository.edit(fixedAssetEntity);
    }

    @Override
    public PageResult<FixedAssetEntity> pageQuery(FixedAssetQueryEntity fixedAssetQueryEntity, PageQueryEntity
    pageQueryEntity) {
        if (StrUtil.isNotBlank(fixedAssetQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), fixedAssetQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                fixedAssetQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<FixedAssetEntity> pageResult = fixedAssetRepository.pageQuery(fixedAssetQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public Response importSave(FixedAssetEntity entity, Integer importType) {

        FixedAssetEntity fixedAssetEntity = fixedAssetRepository.getByTagNum(entity.getTagNum());
        if (importType.equals(ImportTypeEnum.OVERRIDE.getType())) {
            //覆盖
            if (ObjectUtil.isNull(fixedAssetEntity)) {
                return Response.fail(BasicDataResponseCode.TAG_NUM_IS_NOT_EXISTED, entity.getTagNum());
            }
            fixedAssetRepository.edit(entity);
        }else if (importType.equals(ImportTypeEnum.APPEND.getType())) {
            //追加
            if (ObjectUtil.isNotNull(fixedAssetEntity)) {
                return Response.fail(BasicDataResponseCode.TAG_NUM_IS_EXISTED, entity.getTagNum());
            }
            fixedAssetRepository.add(entity);
        }
        return Response.OK_VOID;
    }
}