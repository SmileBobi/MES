package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.FirstSampleReportDO;
import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.entity.FirstSampleReportEntity;
import cn.com.pinai.center.bean.entity.FirstSampleReportQueryEntity;
import cn.com.pinai.center.converter.FirstSampleReportConverter;
import cn.com.pinai.center.mapper.FirstSampleReportMapper;
import cn.com.pinai.center.repository.FirstSampleReportRepository;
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
    * 首样报告 数据操作层
    * </p>
*
* @author pinai
* @since 2024-05-29 15:13:19
*/
@Repository
public class FirstSampleReportRepositoryImpl extends ServiceImpl<FirstSampleReportMapper, FirstSampleReportDO> implements
FirstSampleReportRepository {

    @Resource
    private FirstSampleReportConverter firstSampleReportConverter;

    @Override
    public boolean add(List<FirstSampleReportDO> data) {
        return super.saveBatch(data);
    }

    @Override
    public boolean edit(FirstSampleReportEntity firstSampleReportEntity) {
        LambdaUpdateWrapper<FirstSampleReportDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new FirstSampleReportDO(), updateWrapper);
    }

    @Override
    public PageResult<FirstSampleReportEntity> pageQuery(FirstSampleReportQueryEntity firstSampleReportQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<FirstSampleReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(firstSampleReportQueryEntity);
        Page<FirstSampleReportDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return firstSampleReportConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<FirstSampleReportEntity> list(FirstSampleReportQueryEntity firstSampleReportQueryEntity) {
        LambdaQueryWrapper<FirstSampleReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(firstSampleReportQueryEntity);
        queryWrapper.orderByDesc(FirstSampleReportDO::getCreateTime);
        return firstSampleReportConverter.dosToEntities(super.list(queryWrapper));
    }
}