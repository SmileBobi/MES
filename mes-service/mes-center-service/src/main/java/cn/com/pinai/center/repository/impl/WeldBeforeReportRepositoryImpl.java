package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.WeldBeforeReportDO;
import cn.com.pinai.center.bean.entity.WeldBeforeReportEntity;
import cn.com.pinai.center.bean.entity.WeldBeforeReportQueryEntity;
import cn.com.pinai.center.converter.WeldBeforeReportConverter;
import cn.com.pinai.center.mapper.WeldBeforeReportMapper;
import cn.com.pinai.center.repository.WeldBeforeReportRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 3514线焊接前报工明细表 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2024-04-17 14:28:59
 */
@Repository
public class WeldBeforeReportRepositoryImpl extends ServiceImpl<WeldBeforeReportMapper, WeldBeforeReportDO> implements
        WeldBeforeReportRepository {

    @Resource
    private WeldBeforeReportConverter weldBeforeReportConverter;

    @Override
    public boolean add(WeldBeforeReportEntity weldBeforeReportEntity) {
        WeldBeforeReportDO weldBeforeReportDO = weldBeforeReportConverter.entityToDo
                (weldBeforeReportEntity);
        return super.save(weldBeforeReportDO);
    }

    @Override
    public boolean edit(WeldBeforeReportEntity weldBeforeReportEntity) {
        LambdaUpdateWrapper<WeldBeforeReportDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new WeldBeforeReportDO(), updateWrapper);
    }

    @Override
    public PageResult<WeldBeforeReportEntity> pageQuery(WeldBeforeReportQueryEntity weldBeforeReportQueryEntity,
                                                        PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<WeldBeforeReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(weldBeforeReportQueryEntity);
        Page<WeldBeforeReportDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return weldBeforeReportConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<WeldBeforeReportEntity> list(WeldBeforeReportQueryEntity weldBeforeReportQueryEntity) {
        LambdaQueryWrapper<WeldBeforeReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(weldBeforeReportQueryEntity);
        return weldBeforeReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<WeldBeforeReportEntity> getInfoByGaugeCodeAndPositions(String gaugeCode, List<String> positions, List<String> productionCodes) {
        LambdaQueryWrapper<WeldBeforeReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(WeldBeforeReportDO::getGaugeCode, gaugeCode);
        queryWrapper.in(WeldBeforeReportDO::getPosition, positions);
        queryWrapper.in(WeldBeforeReportDO::getMaterialProductionCode, productionCodes);
        return weldBeforeReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public WeldBeforeReportEntity getByMaterialProductionCodeAndPointInfo(String materialProductionCode, Integer pointInfo) {
        LambdaQueryWrapper<WeldBeforeReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(WeldBeforeReportDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.eq(WeldBeforeReportDO::getPointInfo, pointInfo);
        return weldBeforeReportConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<WeldBeforeReportEntity> getByMaterialProductionCode(String materialProductionCode) {
        LambdaQueryWrapper<WeldBeforeReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(WeldBeforeReportDO::getMaterialProductionCode, materialProductionCode);
        return weldBeforeReportConverter.dosToEntities(super.list(queryWrapper));
    }
}