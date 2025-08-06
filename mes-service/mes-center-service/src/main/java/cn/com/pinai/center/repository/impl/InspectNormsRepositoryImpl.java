package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.req.InspectNormsQueryReq;
import cn.com.pinai.center.bean.dataobject.InspectNormsDO;
import cn.com.pinai.center.bean.entity.InspectNormsEntity;
import cn.com.pinai.center.bean.entity.InspectNormsQueryEntity;
import cn.com.pinai.center.converter.InspectNormsConverter;
import cn.com.pinai.center.mapper.InspectNormsMapper;
import cn.com.pinai.center.repository.InspectNormsRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
    * 检验规格 数据操作层
    * </p>
*
* @author pinai
* @since 2024-05-21 15:34:44
*/
@Repository
public class InspectNormsRepositoryImpl extends ServiceImpl<InspectNormsMapper, InspectNormsDO> implements InspectNormsRepository {

    @Resource
    private InspectNormsConverter inspectNormsConverter;

    @Override
    public boolean add(InspectNormsEntity inspectNormsEntity) {
        InspectNormsDO inspectNormsDO = inspectNormsConverter.entityToDo(inspectNormsEntity);
        return super.save(inspectNormsDO);
    }

    @Override
    public boolean edit(InspectNormsEntity inspectNormsEntity) {
        InspectNormsDO inspectNormsDO = inspectNormsConverter.entityToDo(inspectNormsEntity);
        return super.updateById(inspectNormsDO);
    }

    @Override
    public PageResult<InspectNormsEntity> pageQuery(InspectNormsQueryEntity inspectNormsQueryEntity,PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<InspectNormsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(inspectNormsQueryEntity);
        Page<InspectNormsDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return inspectNormsConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<InspectNormsEntity> list(InspectNormsQueryEntity inspectNormsQueryEntity) {
        LambdaQueryWrapper<InspectNormsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(inspectNormsQueryEntity);
        return inspectNormsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Boolean deleteById(Long id) {
        LambdaQueryWrapper<InspectNormsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(InspectNormsDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public List<InspectNormsEntity> getNorms(InspectNormsQueryReq inspectNormsQueryReq) {
        LambdaQueryWrapper<InspectNormsDO> queryWrapper = Wrappers.lambdaQuery(new InspectNormsDO());
        queryWrapper.eq(InspectNormsDO::getInspectCode, inspectNormsQueryReq.getInspectCode());
        queryWrapper.eq(InspectNormsDO::getMaterialCode, inspectNormsQueryReq.getMaterialCode());
        queryWrapper.orderByDesc(InspectNormsDO::getCreateTime);
        return inspectNormsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public InspectNormsEntity getById(Long inspectNormsId) {
        LambdaQueryWrapper<InspectNormsDO> queryWrapper = Wrappers.lambdaQuery(new InspectNormsDO());
        queryWrapper.eq(InspectNormsDO::getId, inspectNormsId);
        return inspectNormsConverter.doToEntity(super.getOne(queryWrapper));
    }
}