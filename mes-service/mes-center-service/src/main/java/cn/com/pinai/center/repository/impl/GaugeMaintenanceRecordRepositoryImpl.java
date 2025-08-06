package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeMaintenanceRecordDO;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordQueryEntity;
import cn.com.pinai.center.converter.GaugeMaintenanceRecordConverter;
import cn.com.pinai.center.mapper.GaugeMaintenanceRecordMapper;
import cn.com.pinai.center.repository.GaugeMaintenanceRecordRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.GlobalConstant;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Repository
public class GaugeMaintenanceRecordRepositoryImpl extends ServiceImpl<GaugeMaintenanceRecordMapper, GaugeMaintenanceRecordDO> implements GaugeMaintenanceRecordRepository {

    @Resource
    private GaugeMaintenanceRecordConverter gaugeMaintenanceRecordConverter;

    @Resource
    private GaugeMaintenanceRecordMapper gaugeMaintenanceRecordMapper;

    @Override
    public boolean add(GaugeMaintenanceRecordEntity gaugeMaintenanceRecordEntity) {
        GaugeMaintenanceRecordDO gaugeMaintenanceRecordDO = gaugeMaintenanceRecordConverter.entityToDo(gaugeMaintenanceRecordEntity);
        return super.save(gaugeMaintenanceRecordDO);
    }

    @Override
    public boolean edit(GaugeMaintenanceRecordEntity recordEntity) {
        LambdaUpdateWrapper<GaugeMaintenanceRecordDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(GaugeMaintenanceRecordDO::getGaugeCode, recordEntity.getGaugeCode());
        updateWrapper.isNull(GaugeMaintenanceRecordDO::getResult);
        updateWrapper.set(GaugeMaintenanceRecordDO::getResult, recordEntity.getResult());
        updateWrapper.set(GaugeMaintenanceRecordDO::getRelatedFile, recordEntity.getRelatedFile(), GlobalConstant.MYBATIS_CONSTANT.MAPPING);
        updateWrapper.set(GaugeMaintenanceRecordDO::getUpdateTime, new Date());
        return super.update(updateWrapper);
    }

    @Override
    public PageResult<GaugeMaintenanceRecordEntity> pageQuery(GaugeMaintenanceRecordQueryEntity gaugeMaintenanceRecordQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeMaintenanceRecordDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeMaintenanceRecordQueryEntity);
        queryWrapper.orderByDesc(GaugeMaintenanceRecordDO::getCreateTime);
        Page<GaugeMaintenanceRecordDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeMaintenanceRecordConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<GaugeMaintenanceRecordEntity> listByGaugeCode(String gaugeCode) {
        LambdaQueryWrapper<GaugeMaintenanceRecordDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.orderByDesc(GaugeMaintenanceRecordDO::getCreateTime);
        return gaugeMaintenanceRecordConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public GaugeMaintenanceRecordEntity getOneById(Integer id) {
        LambdaQueryWrapper<GaugeMaintenanceRecordDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeMaintenanceRecordDO::getId, id);
        return gaugeMaintenanceRecordConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public GaugeMaintenanceRecordEntity getOneByCodeAndStatus(String gaugeCode) {
        LambdaQueryWrapper<GaugeMaintenanceRecordDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeMaintenanceRecordDO::getGaugeCode, gaugeCode);
        queryWrapper.isNull(GaugeMaintenanceRecordDO::getResult);
        return gaugeMaintenanceRecordConverter.doToEntity(super.getOne(queryWrapper));
    }
}