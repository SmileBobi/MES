package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ProcessConditionControlRecordsDO;
import cn.com.pinai.center.bean.dataobject.PullTestDataDO;
import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsQueryEntity;
import cn.com.pinai.center.converter.ProcessConditionControlRecordsConverter;
import cn.com.pinai.center.mapper.ProcessConditionControlRecordsMapper;
import cn.com.pinai.center.repository.ProcessConditionControlRecordsRepository;
import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.enums.QueryType;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
* <p>
    * 制程条件管制 数据操作层
    * </p>
*
* @author pinai
* @since 2024-06-12 10:59:07
*/
@Repository
public class ProcessConditionControlRecordsRepositoryImpl extends ServiceImpl<ProcessConditionControlRecordsMapper, ProcessConditionControlRecordsDO> implements
ProcessConditionControlRecordsRepository {

    @Resource
    private ProcessConditionControlRecordsConverter processConditionControlRecordsConverter;

    @Override
    public boolean add(List<ProcessConditionControlRecordsDO> dos) {
        return super.saveBatch(dos);
    }

    @Override
    public boolean edit(ProcessConditionControlRecordsEntity processConditionControlRecordsEntity) {
        LambdaUpdateWrapper<ProcessConditionControlRecordsDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new ProcessConditionControlRecordsDO(), updateWrapper);
    }

    @Override
    public PageResult<ProcessConditionControlRecordsEntity> pageQuery(ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ProcessConditionControlRecordsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(processConditionControlRecordsQueryEntity);
        Page<ProcessConditionControlRecordsDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return processConditionControlRecordsConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<ProcessConditionControlRecordsEntity> list(ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity) {
        LambdaQueryWrapper<ProcessConditionControlRecordsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(processConditionControlRecordsQueryEntity);
        return processConditionControlRecordsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<ProcessConditionControlRecordsEntity> groupByCheckTime(ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity) {
        LambdaQueryWrapper<ProcessConditionControlRecordsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(processConditionControlRecordsQueryEntity);
        queryWrapper.groupBy(ProcessConditionControlRecordsDO::getCheckTime);
        queryWrapper.select(ProcessConditionControlRecordsDO::getCheckTime);
        return processConditionControlRecordsConverter.dosToEntities(super.list(queryWrapper));
    }
}