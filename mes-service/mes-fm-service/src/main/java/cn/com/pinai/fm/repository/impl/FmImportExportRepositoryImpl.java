package cn.com.pinai.fm.repository.impl;

import cn.com.pinai.fm.bean.dataobject.FmImportExportDO;
import cn.com.pinai.fm.bean.entity.FmImportExportEntity;
import cn.com.pinai.fm.bean.entity.FmImportExportQueryEntity;
import cn.com.pinai.fm.constant.FmTaskStatusEnum;
import cn.com.pinai.fm.converter.FmImportExportConverter;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.UuidHelper;
import cn.com.pinai.fm.mapper.FmImportExportMapper;
import cn.com.pinai.fm.repository.FmImportExportRepository;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;

@Repository
public class FmImportExportRepositoryImpl extends ServiceImpl<FmImportExportMapper, FmImportExportDO> implements FmImportExportRepository {

    @Resource
    private FmImportExportConverter converter;

    @Override
    public boolean save(FmImportExportEntity fmImportExportEntity) {
        if (StrUtil.isBlank(fmImportExportEntity.getFmTaskId())) {
            fmImportExportEntity.setFmTaskId(UuidHelper.getSimpleUuid());
        }
        return super.save(converter.entityToDo(fmImportExportEntity));
    }

    @Override
    public boolean executeError(String fmTaskId, String errorMsg) {
        LambdaUpdateWrapper<FmImportExportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(FmImportExportDO::getFmTaskId, fmTaskId);
        updateWrapper.set(FmImportExportDO::getErrorMsg, errorMsg);
        updateWrapper.set(FmImportExportDO::getStatus, FmTaskStatusEnum.ERROR.getStatus());
        return super.update(updateWrapper);
    }

    @Override
    public boolean taskExecute(String fmTaskId, Integer total, Boolean isUpdateExecutionTime) {
        LambdaUpdateWrapper<FmImportExportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(FmImportExportDO::getFmTaskId, fmTaskId);
        updateWrapper.set(FmImportExportDO::getTotal, total);
        updateWrapper.set(FmImportExportDO::getStatus, FmTaskStatusEnum.EXECUTING.getStatus());
        if (Boolean.TRUE.equals(isUpdateExecutionTime)){
            updateWrapper.set(FmImportExportDO::getExecutionTime, new Date());
        }
        return super.update(updateWrapper);
    }

    @Override
    public boolean taskComplete(String fmTaskId, Integer successCount, Integer failCount, String successFileName, String failFileName) {
        LambdaUpdateWrapper<FmImportExportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(FmImportExportDO::getFmTaskId, fmTaskId);
        updateWrapper.set(FmImportExportDO::getSuccessCount, successCount);
        updateWrapper.set(FmImportExportDO::getFailCount, failCount);
        updateWrapper.set(StrUtil.isNotBlank(successFileName), FmImportExportDO::getSaveFileName, successFileName);
        updateWrapper.set(StrUtil.isNotBlank(failFileName), FmImportExportDO::getFailFileName, failFileName);
        updateWrapper.set(FmImportExportDO::getStatus, FmTaskStatusEnum.COMPLETE.getStatus());
        updateWrapper.set(FmImportExportDO::getCompleteTime, new Date());
        updateWrapper.set(FmImportExportDO::getIsSuccess, failCount == 0);
        return super.update(updateWrapper);
    }

    @Override
    public PageResult<FmImportExportEntity> pageQuery(FmImportExportQueryEntity fmImportExportQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<FmImportExportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(fmImportExportQueryEntity);
        queryWrapper.orderByDesc(FmImportExportDO::getId);
        Page page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return converter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public boolean updateByFmTaskId(String fmTaskId, String status, int total,int error) {
        LambdaUpdateWrapper<FmImportExportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(FmImportExportDO::getFmTaskId, fmTaskId);
        updateWrapper.set(FmImportExportDO::getStatus, status);
        updateWrapper.set(FmImportExportDO::getCompleteTime, new Date());
        updateWrapper.set(FmImportExportDO::getSuccessCount, total-error);
        updateWrapper.set(FmImportExportDO::getFailCount, error);
        return super.update(updateWrapper);
    }
}
