package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.BlisterBoxReportDO;
import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.entity.BlisterBoxReportEntity;
import cn.com.pinai.center.bean.entity.BlisterBoxReportQueryEntity;
import cn.com.pinai.center.converter.BlisterBoxReportConverter;
import cn.com.pinai.center.mapper.BlisterBoxReportMapper;
import cn.com.pinai.center.repository.BlisterBoxReportRepository;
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
    * 吸塑盒报工表 数据操作层
    * </p>
*
* @author pinai
* @since 2023-06-20 08:47:25
*/
@Repository
public class BlisterBoxReportRepositoryImpl extends ServiceImpl<BlisterBoxReportMapper, BlisterBoxReportDO> implements
BlisterBoxReportRepository {

    @Resource
    private BlisterBoxReportConverter blisterBoxReportConverter;

    @Override
    public boolean add(BlisterBoxReportEntity blisterBoxReportEntity) {
        BlisterBoxReportDO blisterBoxReportDO = blisterBoxReportConverter.entityToDo
(blisterBoxReportEntity);
        return super.save(blisterBoxReportDO);
    }

    @Override
    public boolean edit(BlisterBoxReportEntity blisterBoxReportEntity) {
        LambdaUpdateWrapper<BlisterBoxReportDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new BlisterBoxReportDO(), updateWrapper);
    }

    @Override
    public PageResult<BlisterBoxReportEntity> pageQuery(BlisterBoxReportQueryEntity blisterBoxReportQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<BlisterBoxReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(blisterBoxReportQueryEntity);
        Page<BlisterBoxReportDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return blisterBoxReportConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<BlisterBoxReportEntity> list(BlisterBoxReportQueryEntity blisterBoxReportQueryEntity) {
        LambdaQueryWrapper<BlisterBoxReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(blisterBoxReportQueryEntity);
        queryWrapper.orderByDesc(BlisterBoxReportDO::getCreateTime);
        queryWrapper.last(" limit 500000 ");
        return blisterBoxReportConverter.dosToEntities(super.list(queryWrapper));
    }
}