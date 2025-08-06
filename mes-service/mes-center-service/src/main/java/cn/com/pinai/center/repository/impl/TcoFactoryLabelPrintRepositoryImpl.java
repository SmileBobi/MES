package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.TcoFactoryLabelPrintDO;
import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintEntity;
import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintQueryEntity;
import cn.com.pinai.center.converter.TcoFactoryLabelPrintConverter;
import cn.com.pinai.center.mapper.TcoFactoryLabelPrintMapper;
import cn.com.pinai.center.repository.TcoFactoryLabelPrintRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;

/**
 * @author linpl
 */
@Repository
public class TcoFactoryLabelPrintRepositoryImpl
        extends ServiceImpl<TcoFactoryLabelPrintMapper, TcoFactoryLabelPrintDO>
        implements TcoFactoryLabelPrintRepository {

    @Resource
    private TcoFactoryLabelPrintConverter tcoFactoryLabelPrintConverter;
    @Resource
    private IdGenerator idGenerator;

    @Override
    public void add(TcoFactoryLabelPrintEntity tcoFactoryLabelPrintEntity) {
        TcoFactoryLabelPrintDO tcoFactoryLabelPrintDO = tcoFactoryLabelPrintConverter.entityToDo(tcoFactoryLabelPrintEntity);
        super.save(tcoFactoryLabelPrintDO);
    }


    @Override
    public PageResult<TcoFactoryLabelPrintEntity> pageQuery(TcoFactoryLabelPrintQueryEntity tcoFactoryLabelPrintQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TcoFactoryLabelPrintDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(tcoFactoryLabelPrintQueryEntity);
        queryWrapper.orderByDesc(TcoFactoryLabelPrintDO::getCreateTime);
        Page<TcoFactoryLabelPrintDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<TcoFactoryLabelPrintDO> pageResult = super.page(page, queryWrapper);
        return tcoFactoryLabelPrintConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public String getNextPackageCode(Date printTime, String factoryMaterialCode, String productionLine, String dc, Integer count) {
        return idGenerator.getTcoNextPackageCode(printTime, factoryMaterialCode, productionLine, dc, count);
    }

    @Override
    public TcoFactoryLabelPrintEntity geOneByFactoryCode(String factoryCode) {
        LambdaQueryWrapper<TcoFactoryLabelPrintDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFactoryLabelPrintDO::getPackageCode, factoryCode);
        return tcoFactoryLabelPrintConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(String packageCode) {
        LambdaQueryWrapper<TcoFactoryLabelPrintDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFactoryLabelPrintDO::getPackageCode, packageCode);
        return super.remove(queryWrapper);
    }
}
