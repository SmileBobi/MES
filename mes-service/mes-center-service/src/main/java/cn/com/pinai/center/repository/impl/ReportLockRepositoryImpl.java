package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ReportLockDO;
import cn.com.pinai.center.bean.entity.ReportLockEntity;
import cn.com.pinai.center.converter.ReportLockConverter;
import cn.com.pinai.center.mapper.ReportLockMapper;
import cn.com.pinai.center.repository.ReportLockRepository;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 物料工序报工表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
@Repository
@Slf4j
public class ReportLockRepositoryImpl extends ServiceImpl<ReportLockMapper, ReportLockDO>implements
        ReportLockRepository {
    @Resource
    private ReportLockConverter reportLockConverter;

    @Resource
    private ReportLockMapper reportLockMapper;

    @Override
    public void batchSaveReportLock(List<ReportLockEntity> reportLockEntities) {
        List<ReportLockDO> reportLockDOs = reportLockConverter.entitiesToDos(reportLockEntities);
        super.saveBatch(reportLockDOs);
    }

    @Override
    public void batchDelReportLock(List<String> materialProductionCodes) {
        reportLockMapper.deleteByCodes(materialProductionCodes);
    }

    @Override
    public List<ReportLockEntity> getByMaterialCode(String materialProductionCode) {
        LambdaQueryWrapper<ReportLockDO> queryWrapper = Wrappers.lambdaQuery(new ReportLockDO());
        queryWrapper.eq(ReportLockDO::getMaterialProductionCode, materialProductionCode);
        return reportLockConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public void delReportLock(String materialProductionCode) {
        reportLockMapper.delete(new LambdaQueryWrapper<ReportLockDO>().eq(ReportLockDO::getMaterialProductionCode, materialProductionCode));
    }
}