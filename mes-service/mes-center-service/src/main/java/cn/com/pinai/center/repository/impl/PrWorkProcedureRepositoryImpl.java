package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.PrWorkProcedureDO;
import cn.com.pinai.center.bean.entity.PrWorkProcedureEntity;
import cn.com.pinai.center.bean.entity.PrWorkProcedureQueryEntity;
import cn.com.pinai.center.converter.PrWorkProcedureConverter;
import cn.com.pinai.center.enums.NonScanRepostEnum;
import cn.com.pinai.center.mapper.PrWorkProcedureMapper;
import cn.com.pinai.center.repository.PrWorkProcedureRepository;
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
 * 数据操作层
 * </p>
 *
 * @author
 * @since 2022-01-04 10:46:59
 */
@Repository
public class PrWorkProcedureRepositoryImpl extends ServiceImpl<PrWorkProcedureMapper, PrWorkProcedureDO> implements
        PrWorkProcedureRepository {

    @Resource
    private PrWorkProcedureConverter prWorkProcedureConverter;

    @Resource
    private PrWorkProcedureMapper prWorkProcedureMapper;

    @Override
    public boolean add(PrWorkProcedureEntity prWorkProcedureEntity) {
        PrWorkProcedureDO prWorkProcedureDO = prWorkProcedureConverter.entityToDo
                (prWorkProcedureEntity);
        return super.save(prWorkProcedureDO);
    }

    @Override
    public boolean edit(PrWorkProcedureEntity prWorkProcedureEntity) {
        LambdaUpdateWrapper<PrWorkProcedureDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(updateWrapper);
    }

    @Override
    public PageResult<PrWorkProcedureEntity> pageQuery(PrWorkProcedureQueryEntity prWorkProcedureQueryEntity,
                                                       PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<PrWorkProcedureDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(prWorkProcedureQueryEntity);
        Page<PrWorkProcedureDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return prWorkProcedureConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<PrWorkProcedureEntity> list(PrWorkProcedureQueryEntity prWorkProcedureQueryEntity) {
        LambdaQueryWrapper<PrWorkProcedureDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(prWorkProcedureQueryEntity);
        return prWorkProcedureConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<PrWorkProcedureEntity> queryAllByProcessCode(String processCode) {
        LambdaQueryWrapper<PrWorkProcedureDO> queryWrapper = Wrappers.lambdaQuery(PrWorkProcedureDO.class);
        queryWrapper.eq(PrWorkProcedureDO::getProcessCode, processCode);
        queryWrapper.orderByAsc(PrWorkProcedureDO::getSerialNum);
        return prWorkProcedureConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Boolean deleteByProcessCode(String code) {
        LambdaQueryWrapper<PrWorkProcedureDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PrWorkProcedureDO::getProcessCode, code);
        return super.remove(queryWrapper);
    }

    @Override
    public Boolean addList(List<PrWorkProcedureEntity> procedureEntities) {
        return super.saveBatch(prWorkProcedureConverter.entitiesToDos(procedureEntities));
    }

    @Override
    public PrWorkProcedureEntity queryById(String id) {
        return prWorkProcedureConverter.doToEntity(super.getById(id));
    }

    @Override
    public List<PrWorkProcedureEntity> queryNonScanBeforeById(String id) {
        PrWorkProcedureEntity entity = queryById(id);
        LambdaQueryWrapper<PrWorkProcedureDO> queryWrapper = Wrappers.lambdaQuery(PrWorkProcedureDO.class);
        queryWrapper.eq(PrWorkProcedureDO::getProcessCode, entity.getProcessCode());
        queryWrapper.eq(PrWorkProcedureDO::getWorkReportNonScan, NonScanRepostEnum.NEED_NON_SCAN_REPORT.getCode());
        queryWrapper.lt(PrWorkProcedureDO::getSerialNum, entity.getSerialNum());
        queryWrapper.orderByAsc(PrWorkProcedureDO::getSerialNum);
        return prWorkProcedureConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<PrWorkProcedureEntity> queryNonScanReportByProcessCode(String processCode) {
        LambdaQueryWrapper<PrWorkProcedureDO> queryWrapper = Wrappers.lambdaQuery(PrWorkProcedureDO.class);
        queryWrapper.eq(PrWorkProcedureDO::getProcessCode, processCode);
        queryWrapper.eq(PrWorkProcedureDO::getWorkReportNonScan, NonScanRepostEnum.NEED_NON_SCAN_REPORT.getCode());
        queryWrapper.orderByAsc(PrWorkProcedureDO::getSerialNum);
        return prWorkProcedureConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public PrWorkProcedureEntity getOneByProcessCodeAndWorkProcedureCode(String processCode, String workProcedureCode) {
        LambdaQueryWrapper<PrWorkProcedureDO> queryWrapper = Wrappers.lambdaQuery(PrWorkProcedureDO.class);
        queryWrapper.eq(PrWorkProcedureDO::getProcessCode, processCode);
        queryWrapper.eq(PrWorkProcedureDO::getWorkProcedureCode, workProcedureCode);
        return prWorkProcedureConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<PrWorkProcedureEntity> queryAllReportWorkProcedure(String code) {
        LambdaQueryWrapper<PrWorkProcedureDO> queryWrapper = Wrappers.lambdaQuery(PrWorkProcedureDO.class);
        queryWrapper.eq(PrWorkProcedureDO::getProcessCode, code);
        queryWrapper.eq(PrWorkProcedureDO::getWorkReport,Boolean.TRUE);
        queryWrapper.orderByAsc(PrWorkProcedureDO::getSerialNum);
        return prWorkProcedureConverter.dosToEntities(super.list(queryWrapper));
    }
}