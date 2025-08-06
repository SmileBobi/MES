package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintEntity;
import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintQueryEntity;
import cn.com.pinai.center.repository.TcoFactoryLabelPrintRepository;
import cn.com.pinai.center.service.TcoFactoryLabelPrintServiceI;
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
 * TCO标签打印服务impl
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Service
public class TcoFactoryLabelPrintServiceImpl implements TcoFactoryLabelPrintServiceI {

    @Resource
    private TcoFactoryLabelPrintRepository tcoFactoryLabelPrintRepository;

    @Resource
    private UserFeign userFeign;


    @Override
    public void add(TcoFactoryLabelPrintEntity tcoFactoryLabelPrintEntity) {
        tcoFactoryLabelPrintRepository.add(tcoFactoryLabelPrintEntity);
    }


    @Override
    public PageResult<TcoFactoryLabelPrintEntity> pageQuery(TcoFactoryLabelPrintQueryEntity tcoFactoryLabelPrintQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(tcoFactoryLabelPrintQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), tcoFactoryLabelPrintQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                tcoFactoryLabelPrintQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TcoFactoryLabelPrintEntity> pageResult = tcoFactoryLabelPrintRepository.pageQuery(tcoFactoryLabelPrintQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public String getNextPackageCode(Date printTime, String factoryMaterialCode, String productionLine, String dc, Integer count) {
        return tcoFactoryLabelPrintRepository.getNextPackageCode(printTime, factoryMaterialCode, productionLine, dc, count);
    }

    @Override
    public TcoFactoryLabelPrintEntity geOneByFactoryCode(String factoryCode) {
        return tcoFactoryLabelPrintRepository.geOneByFactoryCode(factoryCode);
    }

    @Override
    public boolean delete(String packageCode) {
        return tcoFactoryLabelPrintRepository.delete(packageCode);
    }
}
