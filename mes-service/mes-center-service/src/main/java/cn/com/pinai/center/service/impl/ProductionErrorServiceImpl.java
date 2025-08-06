package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.ProductionErrorEntity;
import cn.com.pinai.center.bean.entity.ProductionErrorQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.DailyStatisticsResponseCode;
import cn.com.pinai.center.repository.ProductionErrorRepository;
import cn.com.pinai.center.service.ProductionErrorService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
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
* 生产异常原因表 服务实现类
* </p>
*
* @author linpl
* @since 2022-04-21 14:53:46
*/
@Service
public class ProductionErrorServiceImpl implements ProductionErrorService {

    @Resource
    private ProductionErrorRepository productionErrorRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public void add(ProductionErrorEntity productionErrorEntity) {
        // TODO:校验重复
        ProductionErrorEntity entity = productionErrorRepository.getByEntity(productionErrorEntity);
        Assert.isNull(entity, BasicDataResponseCode.PRODUCTION_ERROR_EXISTED);

        productionErrorEntity.setStatus(CheckStatusType.NO_CHECK);
        productionErrorRepository.add(productionErrorEntity);
    }

    @Override
    public void edit(ProductionErrorEntity productionErrorEntity) {
        // TODO:校验重复
        ProductionErrorEntity entity = productionErrorRepository.getByCode(productionErrorEntity.getErrorCode());
        Assert.notNull(entity, BasicDataResponseCode.PRODUCTION_ERROR_EXISTED);

        productionErrorRepository.edit(productionErrorEntity);
    }

    @Override
    public PageResult<ProductionErrorEntity> pageQuery(ProductionErrorQueryEntity productionErrorQueryEntity, PageQueryEntity
    pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(productionErrorQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), productionErrorQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                productionErrorQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }else{
                List<String> isNotExist = new ArrayList();
                isNotExist.add("0000000");
                productionErrorQueryEntity.setUserIds(isNotExist);
            }
        }
        PageResult<ProductionErrorEntity> pageResult = productionErrorRepository.pageQuery(productionErrorQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public void delete(String errorCode) {
        ProductionErrorEntity entity = productionErrorRepository.getOne(errorCode);
        Assert.notNull(entity, DailyStatisticsResponseCode.PRODUCTION_ERROR_NOT_EXISTED, errorCode);
        Assert.notEquals(entity.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.PRODUCTION_ERROR_AUDITED, errorCode);
        productionErrorRepository.delete(errorCode);
    }

    @Override
    public void audit(String errorCode) {
        ProductionErrorEntity entity = productionErrorRepository.getOne(errorCode);
        Assert.notNull(entity, DailyStatisticsResponseCode.PRODUCTION_ERROR_NOT_EXISTED, errorCode);
        Assert.notEquals(entity.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.PRODUCTION_ERROR_AUDITED, errorCode);
        productionErrorRepository.audit(errorCode);
    }

    @Override
    public void cancelAudit(String errorCode) {
        ProductionErrorEntity entity = productionErrorRepository.getOne(errorCode);
        Assert.notNull(entity, DailyStatisticsResponseCode.PRODUCTION_ERROR_NOT_EXISTED, errorCode);
        Assert.equals(entity.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.PRODUCTION_ERROR_AUDIT_CANCELED, errorCode);
        productionErrorRepository.cancelAudit(errorCode);
    }

    @Override
    public List<ProductionErrorEntity> queryErrorListByReason(String errorReason) {
        return productionErrorRepository.queryErrorListByReason(errorReason);
    }
}