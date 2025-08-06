package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.dataobject.GaugeReviewDO;
import cn.com.pinai.center.bean.entity.GaugeReviewEntity;
import cn.com.pinai.center.converter.GaugeConverter;
import cn.com.pinai.center.converter.GaugeReviewConverter;
import cn.com.pinai.center.mapper.GaugeReviewMapper;
import cn.com.pinai.center.repository.GaugeReviewRepository;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;


/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author junhe
 * @since 2024-03-05 11:35:07
 */
@Repository
public class GaugeReviewRepositoryImpl extends ServiceImpl<GaugeReviewMapper, GaugeReviewDO> implements GaugeReviewRepository {

    @Resource
    private GaugeReviewConverter gaugeReviewConverter;


    @Override
    public boolean review(GaugeReviewEntity gaugeReviewEntity) {
        GaugeReviewDO GaugeReviewDO = gaugeReviewConverter.entityToDo(gaugeReviewEntity);
        return super.save(GaugeReviewDO);
    }

    @Override
    public List<GaugeReviewEntity> getGaugeReviewsByGaugeCode(String gaugeCode){
        LambdaQueryWrapper<GaugeReviewDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeReviewDO::getGaugeCode, gaugeCode);
        return gaugeReviewConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean backReview(String gaugeCode) {
            LambdaQueryWrapper<GaugeReviewDO> queryWrapper = Wrappers.lambdaQuery();
            queryWrapper.eq(GaugeReviewDO::getGaugeCode, gaugeCode);
            return super.remove(queryWrapper);
    }

}