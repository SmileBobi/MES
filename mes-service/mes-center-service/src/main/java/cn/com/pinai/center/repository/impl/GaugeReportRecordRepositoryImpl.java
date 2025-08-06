package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeReportRecordDO;
import cn.com.pinai.center.bean.entity.GaugeReportRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeReportRecordQueryEntity;
import cn.com.pinai.center.converter.GaugeReportRecordConverter;
import cn.com.pinai.center.mapper.GaugeReportRecordMapper;
import cn.com.pinai.center.repository.GaugeReportRecordRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * 治具报工记录数据操作层
 *
 * @author pinai
 * @since 2024-04-26 11:35:07
 */
@Repository
public class GaugeReportRecordRepositoryImpl extends ServiceImpl<GaugeReportRecordMapper, GaugeReportRecordDO> implements GaugeReportRecordRepository {

    @Resource
    private GaugeReportRecordConverter gaugeReportRecordConverter;

    @Resource
    private GaugeReportRecordMapper gaugeReportRecordMapper;

    @Override
    public boolean del(String id) {
        return super.removeById(id);
    }

    @Override
    public boolean add(GaugeReportRecordEntity gaugeReportRecordEntity) {
        GaugeReportRecordDO gaugeReportRecordDO = gaugeReportRecordConverter.entityToDo(gaugeReportRecordEntity);
        return super.save(gaugeReportRecordDO);
    }

    @Override
    public PageResult<GaugeReportRecordEntity> pageQuery(GaugeReportRecordQueryEntity gaugeReportRecordQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeReportRecordDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeReportRecordQueryEntity);
        queryWrapper.orderByDesc(GaugeReportRecordDO::getCreateTime);
        Page<GaugeReportRecordDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeReportRecordConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<GaugeReportRecordEntity> list(GaugeReportRecordQueryEntity GaugeReportRecordQueryEntity) {
        LambdaQueryWrapper<GaugeReportRecordDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(GaugeReportRecordQueryEntity);
        queryWrapper.orderByDesc(GaugeReportRecordDO::getCreateTime);
        return gaugeReportRecordConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<GaugeReportRecordEntity> getGaugeMaxDate() {
        return gaugeReportRecordMapper.getGaugeMaxDate();
    }

}