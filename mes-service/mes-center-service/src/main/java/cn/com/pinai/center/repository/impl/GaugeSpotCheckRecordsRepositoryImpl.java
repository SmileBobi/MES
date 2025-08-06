package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeSpotCheckRecordsDO;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckRecordsEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckQueryEntity;
import cn.com.pinai.center.converter.GaugeSpotCheckRecordsConverter;
import cn.com.pinai.center.mapper.GaugeSpotCheckRecordsMapper;
import cn.com.pinai.center.repository.GaugeSpotCheckRecordsRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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
public class GaugeSpotCheckRecordsRepositoryImpl extends ServiceImpl<GaugeSpotCheckRecordsMapper, GaugeSpotCheckRecordsDO> implements GaugeSpotCheckRecordsRepository {

    @Resource
    private GaugeSpotCheckRecordsConverter gaugeSpotCheckRecordsConverter;



    @Override
    public PageResult<GaugeSpotCheckRecordsEntity> pageQuery(GaugeSpotCheckQueryEntity gaugeSpotCheckRecordsQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeSpotCheckRecordsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeSpotCheckRecordsQueryEntity);
        queryWrapper.orderByDesc(GaugeSpotCheckRecordsDO::getCreateTime);
        Page<GaugeSpotCheckRecordsDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeSpotCheckRecordsConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }
}