package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.CCDReportPointDataDO;
import cn.com.pinai.center.bean.dataobject.GaugeYieldWarningDO;
import cn.com.pinai.center.bean.dataobject.LaserPointDataDO;
import cn.com.pinai.center.bean.entity.CCDReportPointDataQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningQueryEntity;
import cn.com.pinai.center.bean.entity.LaserPointDataEntity;
import cn.com.pinai.center.bean.entity.TfofCCDPointDataEntity;
import cn.com.pinai.center.converter.CCDReportPointDataConverter;
import cn.com.pinai.center.mapper.CCDReportPointDataMapper;
import cn.com.pinai.center.repository.CCDReportPointRepository;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * 激光焊接点位信息数据操作层
 */
@Repository
public class CCDReportPointRepositoryImpl extends ServiceImpl<CCDReportPointDataMapper, CCDReportPointDataDO> implements CCDReportPointRepository {

    @Resource
    private CCDReportPointDataConverter ccdReportPointDataConverter;

    @Resource
    private CCDReportPointDataMapper ccdReportPointDataMapper;

    @Override
    public boolean add(TfofCCDPointDataEntity tfofCCDPointDataEntity) {
        CCDReportPointDataDO ccdReportPointDataDO = ccdReportPointDataConverter.entityToDo(tfofCCDPointDataEntity);
        return super.save(ccdReportPointDataDO);
    }

    @Override
    public List<TfofCCDPointDataEntity> getPointsByTagAndCode(String materialProductionCode, String tag) {
        LambdaQueryWrapper<CCDReportPointDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CCDReportPointDataDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.in(CCDReportPointDataDO::getTag,tag);
        return ccdReportPointDataConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<TfofCCDPointDataEntity> getPointsByCode(String materialProductionCode, List<Integer> points) {
        LambdaQueryWrapper<CCDReportPointDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CCDReportPointDataDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.in(CCDReportPointDataDO::getPointId,points);
        return ccdReportPointDataConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<TfofCCDPointDataEntity> getPointsByMaterialProductionCode(String materialProductionCode) {
        LambdaQueryWrapper<CCDReportPointDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CCDReportPointDataDO::getMaterialProductionCode, materialProductionCode);
        return ccdReportPointDataConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Long count(CCDReportPointDataQueryEntity ccdReportPointDataQueryEntity) {
        LambdaQueryWrapper<CCDReportPointDataDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(ccdReportPointDataQueryEntity);
        return super.count(queryWrapper);
    }

    @Override
    public Long getSizebyCode(String materialProductionCode) {
        return ccdReportPointDataMapper.selectCount(new LambdaQueryWrapper<CCDReportPointDataDO>().eq(CCDReportPointDataDO::getMaterialProductionCode, materialProductionCode));
    }

}